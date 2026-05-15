package com.nammaraste.reporter

import android.app.Application
import android.location.Geocoder
import android.location.Location
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asFlow
import androidx.lifecycle.viewModelScope
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import java.util.Locale

sealed class AuthState {
    data object Idle : AuthState()
    data object Loading : AuthState()
    data class Success(val user: User?) : AuthState()
    data class Error(val message: String) : AuthState()
}

sealed class ReportSubmitState {
    data object Idle : ReportSubmitState()
    data object Loading : ReportSubmitState()
    data class Success(val ticketId: String) : ReportSubmitState()
    data class Error(val message: String) : ReportSubmitState()
}

data class LocationData(val location: Location, val address: String)

class AuthViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = UserRepository(NammaRasteDatabase.getDatabase(application).userDao())
    val currentUser: LiveData<User?> = repository.getCurrentUser()
    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            runCatching { repository.login(email, password) }
                .onSuccess { user ->
                    _authState.value = if (user != null) AuthState.Success(user) else AuthState.Error("Invalid email or password")
                }
                .onFailure { _authState.value = AuthState.Error(it.message ?: "Login failed") }
        }
    }

    fun signUp(fullName: String, email: String, phone: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val user = User(fullName = fullName, email = email, phone = phone, password = password)
            runCatching { repository.signUp(user) }
                .onSuccess { _authState.value = AuthState.Success(user) }
                .onFailure { _authState.value = AuthState.Error(it.message ?: "Sign up failed") }
        }
    }

    fun logout() {
        viewModelScope.launch { repository.logout() }
    }

    suspend fun isUserLoggedIn(): Boolean = repository.isUserLoggedIn()
}

class ReportViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = ReportRepository(NammaRasteDatabase.getDatabase(application).reportDao())
    private val _reports = MutableStateFlow<List<Report>>(emptyList())
    val reports: StateFlow<List<Report>> = _reports
    private val _submitState = MutableStateFlow<ReportSubmitState>(ReportSubmitState.Idle)
    val submitState: StateFlow<ReportSubmitState> = _submitState

    val totalCount: LiveData<Int> = repository.getTotalReportsCount()
    val pendingCount: LiveData<Int> = repository.getPendingReportsCount()
    val resolvedCount: LiveData<Int> = repository.getResolvedReportsCount()

    fun observeAll() {
        viewModelScope.launch { repository.getAllReports().asFlow().collect { _reports.value = it } }
    }

    fun observeStatus(status: String) {
        viewModelScope.launch { repository.getReportsByStatus(status).asFlow().collect { _reports.value = it } }
    }

    suspend fun recent(limit: Int): List<Report> = repository.getRecentReports(limit).asFlow().first()

    fun getReport(ticketId: String): LiveData<Report?> = repository.getReportByTicketId(ticketId)

    fun submit(report: Report) {
        viewModelScope.launch {
            _submitState.value = ReportSubmitState.Loading
            runCatching { repository.submitReport(report) }
                .onSuccess { _submitState.value = ReportSubmitState.Success(report.ticketId) }
                .onFailure { _submitState.value = ReportSubmitState.Error(it.message ?: "Failed to submit report") }
        }
    }

    fun updateStatus(report: Report, status: String) {
        viewModelScope.launch { repository.updateReport(report.copy(status = status)) }
    }

    fun delete(report: Report) {
        viewModelScope.launch { repository.deleteReport(report) }
    }
}

class LocationViewModel(application: Application) : AndroidViewModel(application) {
    private val app = application
    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(application)
    private val geocoder = Geocoder(application, Locale.getDefault())
    private val _locationData = MutableStateFlow<LocationData?>(null)
    val locationData: StateFlow<LocationData?> = _locationData
    private val _locationError = MutableStateFlow<String?>(null)
    val locationError: StateFlow<String?> = _locationError
    private val prefs = app.getSharedPreferences(PREFS_NAME, Application.MODE_PRIVATE)

    init {
        loadSavedLocation()
    }

    @Suppress("MissingPermission")
    fun fetchLocation(saveResult: Boolean = false) {
        viewModelScope.launch {
            runCatching { fusedLocationClient.lastLocation.await() }
                .onSuccess { location ->
                    if (location != null) {
                        resolveAddress(location, saveResult)
                    } else {
                        _locationError.value = "Turn on GPS and try again"
                    }
                }
                .onFailure { _locationError.value = it.message ?: "Unable to fetch location" }
        }
    }

    fun correctAndSaveLocation() {
        _locationError.value = null
        fetchLocation(saveResult = true)
    }

    private fun resolveAddress(location: Location, saveResult: Boolean = false) {
        viewModelScope.launch(Dispatchers.IO) {
            val address = runCatching {
                val result = geocoder.getFromLocation(location.latitude, location.longitude, 1)
                result?.firstOrNull()?.let {
                    listOfNotNull(it.thoroughfare, it.subLocality, it.locality, it.adminArea)
                        .distinct()
                        .joinToString(", ")
                }
            }.getOrNull().takeUnless { it.isNullOrBlank() } ?: "Lat ${location.latitude}, Lng ${location.longitude}"

            withContext(Dispatchers.Main) {
                val data = LocationData(location, address)
                _locationData.value = data
                if (saveResult) saveLocation(data)
            }
        }
    }

    private fun loadSavedLocation() {
        val lat = prefs.getString(KEY_LAT, null)?.toDoubleOrNull()
        val lng = prefs.getString(KEY_LNG, null)?.toDoubleOrNull()
        val address = prefs.getString(KEY_ADDRESS, null)
        if (lat != null && lng != null && !address.isNullOrBlank()) {
            val location = Location("saved_location").apply {
                latitude = lat
                longitude = lng
            }
            _locationData.value = LocationData(location, address)
        }
    }

    private fun saveLocation(data: LocationData) {
        prefs.edit()
            .putString(KEY_LAT, data.location.latitude.toString())
            .putString(KEY_LNG, data.location.longitude.toString())
            .putString(KEY_ADDRESS, data.address)
            .apply()
    }

    companion object {
        private const val PREFS_NAME = "profile_prefs"
        private const val KEY_LAT = "saved_lat"
        private const val KEY_LNG = "saved_lng"
        private const val KEY_ADDRESS = "saved_address"
    }
}
