package com.nammaraste.reporter

import android.Manifest
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.FlashOff
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import java.io.File
import java.util.concurrent.Executor

private val Blue = Color(0xFF1565C0)
private val Orange = Color(0xFFF59E0B)
private val Green = Color(0xFF2E7D32)
private val Red = Color(0xFFC62828)
private val Soft = Color(0xFFF4F7FB)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NammaRasteApp() }
    }
}

private sealed class Screen {
    data object Splash : Screen()
    data object Login : Screen()
    data object SignUp : Screen()
    data object Home : Screen()
    data object Camera : Screen()
    data class ReportForm(val imagePath: String) : Screen()
    data class Confirmation(val ticketId: String) : Screen()
    data object Reports : Screen()
    data class Detail(val ticketId: String) : Screen()
    data object Profile : Screen()
}

private data class Copy(
    val app: String,
    val login: String,
    val signup: String,
    val home: String,
    val reportIssue: String,
    val recent: String,
    val allReports: String,
    val issueType: String,
    val severity: String,
    val description: String,
    val submit: String,
    val location: String,
    val gallery: String,
    val delete: String,
    val share: String,
    val map: String
)

private fun copy(kn: Boolean) = if (kn) Copy(
    "ನಮ್ಮ-ರಸ್ತೆ ರಿಪೋರ್ಟರ್", "ಲಾಗಿನ್", "ನೋಂದಣಿ", "ಮುಖಪುಟ", "ಹೊಸ ಸಮಸ್ಯೆ ವರದಿ",
    "ಇತ್ತೀಚಿನ ವರದಿಗಳು", "ಎಲ್ಲಾ ವರದಿಗಳು", "ಸಮಸ್ಯೆಯ ವಿಧ", "ಗಂಭೀರತೆ", "ವಿವರಣೆ",
    "ವರದಿ ಸಲ್ಲಿಸಿ", "ಸ್ಥಳ", "ಗ್ಯಾಲರಿ", "ಅಳಿಸಿ", "ಹಂಚಿ", "ನಕ್ಷೆ"
) else Copy(
    "Namma-Raste Reporter", "Login", "Sign Up", "Home", "Report New Issue",
    "Recent Reports", "All Reports", "Issue Type", "Severity", "Description",
    "Submit Report", "Location", "Gallery", "Delete", "Share", "Map"
)

@Composable
private fun NammaRasteApp(authViewModel: AuthViewModel = viewModel()) {
    var kannada by remember { mutableStateOf(false) }
    val t = copy(kannada)
    var screen by remember { mutableStateOf<Screen>(Screen.Splash) }

    MaterialTheme(
        colorScheme = androidx.compose.material3.lightColorScheme(
            primary = Blue,
            secondary = Orange,
            background = Soft,
            surface = Color.White
        )
    ) {
        Surface(Modifier.fillMaxSize(), color = Soft) {
            Box {
                when (val s = screen) {
                    Screen.Splash -> SplashScreen(t) {
                        screen = if (authViewModel.isUserLoggedIn()) Screen.Home else Screen.Login
                    }
                    Screen.Login -> LoginScreen(t, authViewModel, { screen = Screen.SignUp }, { screen = Screen.Home })
                    Screen.SignUp -> SignUpScreen(t, authViewModel, { screen = Screen.Login }, { screen = Screen.Home })
                    Screen.Home -> HomeScreen(t, authViewModel, { screen = Screen.Camera }, { screen = Screen.Reports }, { screen = Screen.Detail(it) })
                    Screen.Camera -> CameraScreen(t, { screen = Screen.Home }, { screen = Screen.ReportForm(it) })
                    is Screen.ReportForm -> ReportFormScreen(t, s.imagePath, { screen = Screen.Camera }, { screen = Screen.Confirmation(it) })
                    is Screen.Confirmation -> ConfirmationScreen(t, s.ticketId, { screen = Screen.Detail(s.ticketId) }, { screen = Screen.Home })
                    Screen.Reports -> ReportsScreen(t, { screen = Screen.Home }, { screen = Screen.Camera }, { screen = Screen.Detail(it) })
                    is Screen.Detail -> ReportDetailScreen(t, s.ticketId, { screen = Screen.Reports })
                    Screen.Profile -> ProfileScreen(t, { screen = Screen.Home }, authViewModel)
                }

                val showProfileAction = screen is Screen.Home || screen is Screen.Reports || screen is Screen.Detail || screen is Screen.Profile
                Row(
                    modifier = Modifier.align(Alignment.TopEnd).padding(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { kannada = !kannada }) {
                        Icon(Icons.Default.Language, contentDescription = "Switch language", tint = Blue)
                    }
                    if (showProfileAction) {
                        IconButton(onClick = { screen = Screen.Profile }) {
                            Icon(Icons.Default.AccountCircle, contentDescription = "Profile", tint = Blue)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SplashScreen(t: Copy, decide: suspend () -> Unit) {
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(900)
        decide()
    }
    Column(
        Modifier.fillMaxSize().padding(28.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(Modifier.size(108.dp), shape = CircleShape, color = Blue) {
            Icon(Icons.Default.Map, null, Modifier.padding(24.dp), tint = Color.White)
        }
        Text(t.app, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = Blue, modifier = Modifier.padding(top = 18.dp))
        Text("MindMatrix VTU Internship Program", color = Orange, fontWeight = FontWeight.SemiBold)
        CircularProgressIndicator(Modifier.padding(top = 28.dp))
        Text("v1.0.0", Modifier.padding(top = 18.dp), color = Color.Gray)
    }
}

@Composable
private fun LoginScreen(t: Copy, vm: AuthViewModel, toSignUp: () -> Unit, onDone: () -> Unit) {
    val state by vm.authState.collectAsState()
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    val context = LocalContext.current
    LaunchedEffect(state) {
        when (val s = state) {
            is AuthState.Success -> onDone()
            is AuthState.Error -> { error = s.message; Toast.makeText(context, s.message, Toast.LENGTH_SHORT).show() }
            else -> Unit
        }
    }
    AuthScaffold(t.login) {
        OutlinedTextField(email, { email = it }, Modifier.fillMaxWidth(), label = { Text("Email") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email))
        OutlinedTextField(password, { password = it }, Modifier.fillMaxWidth(), label = { Text("Password") }, visualTransformation = PasswordVisualTransformation())
        error?.let { Text(it, color = Red) }
        Button(
            onClick = {
                error = validateAuth(email, password)
                if (error == null) vm.login(email.trim(), password)
            },
            Modifier.fillMaxWidth().height(54.dp),
            enabled = state !is AuthState.Loading
        ) { Text(t.login.uppercase()) }
        TextButton(toSignUp) { Text("Don't have an account? ${t.signup}") }
    }
}

@Composable
private fun SignUpScreen(t: Copy, vm: AuthViewModel, back: () -> Unit, onDone: () -> Unit) {
    val state by vm.authState.collectAsState()
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    LaunchedEffect(state) { if (state is AuthState.Success) onDone(); if (state is AuthState.Error) error = (state as AuthState.Error).message }
    AuthScaffold(t.signup, back) {
        OutlinedTextField(name, { name = it }, Modifier.fillMaxWidth(), label = { Text("Full Name") })
        OutlinedTextField(email, { email = it }, Modifier.fillMaxWidth(), label = { Text("Email") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email))
        OutlinedTextField(phone, { phone = it }, Modifier.fillMaxWidth(), label = { Text("Phone") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
        OutlinedTextField(password, { password = it }, Modifier.fillMaxWidth(), label = { Text("Password") }, visualTransformation = PasswordVisualTransformation())
        OutlinedTextField(confirm, { confirm = it }, Modifier.fillMaxWidth(), label = { Text("Confirm Password") }, visualTransformation = PasswordVisualTransformation())
        error?.let { Text(it, color = Red) }
        Button(
            onClick = {
                error = when {
                    name.isBlank() -> "Full name is required"
                    validateAuth(email, password) != null -> validateAuth(email, password)
                    phone.length < 10 -> "Phone number is invalid"
                    password != confirm -> "Passwords do not match"
                    else -> null
                }
                if (error == null) vm.signUp(name.trim(), email.trim(), phone.trim(), password)
            },
            Modifier.fillMaxWidth().height(54.dp)
        ) { Text(t.signup.uppercase()) }
        TextButton(back) { Text("Already have an account? ${t.login}") }
    }
}

@Composable
private fun AuthScaffold(title: String, back: (() -> Unit)? = null, content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        if (back != null) IconButton(back) { Icon(Icons.Default.ArrowBack, null) }
        Spacer(Modifier.height(72.dp))
        Text(title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = Blue)
        Text("Fast infrastructure reports in under 3 clicks", color = Color.Gray)
        content()
    }
}

private fun validateAuth(email: String, password: String): String? = when {
    email.isBlank() -> "Email is required"
    !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Invalid email format"
    password.length < 6 -> "Password must be at least 6 characters"
    else -> null
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeScreen(t: Copy, authVm: AuthViewModel, newReport: () -> Unit, all: () -> Unit, detail: (String) -> Unit, reportVm: ReportViewModel = viewModel()) {
    val user by authVm.currentUser.observeAsState()
    val locationVm: LocationViewModel = viewModel()
    val savedLocation by locationVm.locationData.collectAsState()
    val total by reportVm.totalCount.observeAsState(0)
    val pending by reportVm.pendingCount.observeAsState(0)
    val resolved by reportVm.resolvedCount.observeAsState(0)
    var recent by remember { mutableStateOf<List<Report>>(emptyList()) }
    LaunchedEffect(Unit) { recent = reportVm.recent(5) }
    LaunchedEffect(savedLocation) {
        if (savedLocation == null) locationVm.fetchLocation()
    }
    Scaffold(topBar = { TopAppBar(title = { Text(t.app) }) }) { pad ->
        LazyColumn(Modifier.fillMaxSize().padding(pad).padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item {
                ElevatedCard(colors = CardDefaults.elevatedCardColors(containerColor = Color.White)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Welcome, ${user?.fullName ?: "User"}!", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.LocationOn, null, tint = Orange)
                            Text(savedLocation?.address ?: "Location unavailable", color = Color.Gray)
                        }
                    }
                }
            }
            item {
                Card(Modifier.fillMaxWidth().height(178.dp).clickable(onClick = newReport), colors = CardDefaults.cardColors(containerColor = Blue), shape = RoundedCornerShape(12.dp)) {
                    Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
                        Icon(Icons.Default.CameraAlt, null, Modifier.size(58.dp), tint = Color.White)
                        Text(t.reportIssue, color = Color.White, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                        Text("Capture photo, location and severity", color = Color.White.copy(alpha = .82f))
                    }
                }
            }
            item { SectionHeader(t.recent, "View All", all) }
            items(recent) { ReportRow(it, detail) }
            item {
                Text("Statistics", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatCard("Total", total, Blue, Modifier.weight(1f))
                    StatCard("Pending", pending, Orange, Modifier.weight(1f))
                    StatCard("Resolved", resolved, Green, Modifier.weight(1f))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ProfileScreen(
    t: Copy,
    back: () -> Unit,
    authVm: AuthViewModel,
    reportVm: ReportViewModel = viewModel(),
    locationVm: LocationViewModel = viewModel()
) {
    val user by authVm.currentUser.observeAsState()
    val total by reportVm.totalCount.observeAsState(0)
    val pending by reportVm.pendingCount.observeAsState(0)
    val resolved by reportVm.resolvedCount.observeAsState(0)
    val location by locationVm.locationData.collectAsState()
    val locationError by locationVm.locationError.collectAsState()

    LaunchedEffect(Unit) {
        if (location == null) locationVm.fetchLocation()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile") },
                navigationIcon = { IconButton(back) { Icon(Icons.Default.ArrowBack, null) } }
            )
        }
    ) { pad ->
        LazyColumn(
            Modifier.fillMaxSize().padding(pad).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                ElevatedCard {
                    Column(
                        Modifier.fillMaxWidth().padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(Modifier.size(84.dp), shape = CircleShape, color = Blue.copy(alpha = 0.14f)) {
                            Icon(Icons.Default.Person, null, Modifier.padding(18.dp), tint = Blue)
                        }
                        Text(user?.fullName ?: "User", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(user?.phone ?: "Phone not available", color = Color.Gray)
                    }
                }
            }
            item {
                Text("Your Reports", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatCard("Total", total, Blue, Modifier.weight(1f))
                    StatCard("Pending", pending, Orange, Modifier.weight(1f))
                    StatCard("Resolved", resolved, Green, Modifier.weight(1f))
                }
            }
            item {
                ElevatedCard {
                    Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.LocationOn, null, tint = Orange)
                            Text("Current Location", fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 8.dp))
                        }
                        Text(location?.address ?: "Fetching location...", color = Color.Gray)
                        location?.let {
                            Text("Lat: %.5f, Lng: %.5f".format(it.location.latitude, it.location.longitude), color = Color.Gray)
                        }
                        locationError?.let { Text(it, color = Red) }
                        OutlinedButton(onClick = { locationVm.correctAndSaveLocation() }) {
                            Text("Correct Location")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatCard(label: String, count: Int, color: Color, modifier: Modifier) {
    ElevatedCard(modifier.height(96.dp)) {
        Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
            Text("$count", color = color, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(label, color = Color.Gray)
        }
    }
}

@Composable
private fun SectionHeader(title: String, action: String, click: () -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(title, Modifier.weight(1f), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
        TextButton(click) { Text(action) }
    }
}

@Composable
private fun CameraScreen(t: Copy, back: () -> Unit, done: (String) -> Unit) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val executor: Executor = ContextCompat.getMainExecutor(context)
    var imageCapture by remember { mutableStateOf<ImageCapture?>(null) }
    var lens by remember { mutableStateOf(CameraSelector.LENS_FACING_BACK) }
    var flash by remember { mutableStateOf(ImageCapture.FLASH_MODE_OFF) }
    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {}
    val galleryLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) done(ImageUtils.copyAndCompressFromUri(context, uri))
    }
    LaunchedEffect(Unit) {
        permissionLauncher.launch(arrayOf(Manifest.permission.CAMERA, Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION))
    }
    Box(Modifier.fillMaxSize().background(Color.Black)) {
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { ctx ->
                val previewView = PreviewView(ctx)
                val providerFuture = ProcessCameraProvider.getInstance(ctx)
                providerFuture.addListener({
                    val provider = providerFuture.get()
                    val preview = Preview.Builder().build().also { it.setSurfaceProvider(previewView.surfaceProvider) }
                    imageCapture = ImageCapture.Builder().setFlashMode(flash).build()
                    provider.unbindAll()
                    provider.bindToLifecycle(lifecycleOwner, CameraSelector.Builder().requireLensFacing(lens).build(), preview, imageCapture)
                }, executor)
                previewView
            },
            update = { view ->
                val providerFuture = ProcessCameraProvider.getInstance(context)
                providerFuture.addListener({
                    val provider = providerFuture.get()
                    val preview = Preview.Builder().build().also { it.setSurfaceProvider(view.surfaceProvider) }
                    imageCapture = ImageCapture.Builder().setFlashMode(flash).build()
                    provider.unbindAll()
                    provider.bindToLifecycle(lifecycleOwner, CameraSelector.Builder().requireLensFacing(lens).build(), preview, imageCapture)
                }, executor)
            }
        )
        Row(Modifier.fillMaxWidth().padding(16.dp).align(Alignment.TopCenter), verticalAlignment = Alignment.CenterVertically) {
            IconButton(back) { Icon(Icons.Default.ArrowBack, null, tint = Color.White) }
            Spacer(Modifier.weight(1f))
            IconButton({ flash = if (flash == ImageCapture.FLASH_MODE_OFF) ImageCapture.FLASH_MODE_ON else ImageCapture.FLASH_MODE_OFF }) {
                Icon(if (flash == ImageCapture.FLASH_MODE_OFF) Icons.Default.FlashOff else Icons.Default.FlashOn, null, tint = Color.White)
            }
        }
        Row(Modifier.fillMaxWidth().padding(26.dp).align(Alignment.BottomCenter), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            IconButton({ galleryLauncher.launch("image/*") }) { Icon(Icons.Default.Image, t.gallery, tint = Color.White) }
            FloatingActionButton({
                val file = File(context.filesDir, "IMG_${System.currentTimeMillis()}.jpg")
                val opts = ImageCapture.OutputFileOptions.Builder(file).build()
                imageCapture?.takePicture(opts, executor, object : ImageCapture.OnImageSavedCallback {
                    override fun onImageSaved(output: ImageCapture.OutputFileResults) = done(ImageUtils.compressCameraFile(file.absolutePath))
                    override fun onError(exception: ImageCaptureException) = Toast.makeText(context, "Capture failed", Toast.LENGTH_SHORT).show()
                })
            }, containerColor = Orange) { Icon(Icons.Default.CameraAlt, null) }
            IconButton({ lens = if (lens == CameraSelector.LENS_FACING_BACK) CameraSelector.LENS_FACING_FRONT else CameraSelector.LENS_FACING_BACK }) {
                Icon(Icons.Default.Sync, "Flip", tint = Color.White)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ReportFormScreen(t: Copy, imagePath: String, back: () -> Unit, done: (String) -> Unit, reportVm: ReportViewModel = viewModel(), locationVm: LocationViewModel = viewModel()) {
    val context = LocalContext.current
    val location by locationVm.locationData.collectAsState()
    val submitState by reportVm.submitState.collectAsState()
    var issue by remember { mutableStateOf("") }
    var issueOpen by remember { mutableStateOf(false) }
    var severity by remember { mutableStateOf("High") }
    var desc by remember { mutableStateOf("") }
    val issues = listOf("Pothole", "Broken Streetlight", "Other")
    LaunchedEffect(Unit) { locationVm.fetchLocation() }
    LaunchedEffect(submitState) { if (submitState is ReportSubmitState.Success) done((submitState as ReportSubmitState.Success).ticketId) }
    Scaffold(topBar = { CenterAlignedTopAppBar(title = { Text("Report Details") }, navigationIcon = { IconButton(back) { Icon(Icons.Default.ArrowBack, null) } }) }) { pad ->
        Column(Modifier.padding(pad).verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            AsyncImage(File(imagePath), null, Modifier.fillMaxWidth().height(230.dp).clip(RoundedCornerShape(12.dp)), contentScale = ContentScale.Crop)
            OutlinedButton(back, Modifier.align(Alignment.CenterHorizontally)) { Text("Change Photo") }
            ExposedDropdownMenuBox(issueOpen, { issueOpen = it }) {
                OutlinedTextField(issue, {}, Modifier.menuAnchor().fillMaxWidth(), label = { Text(t.issueType) }, readOnly = true, trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(issueOpen) })
                ExposedDropdownMenu(issueOpen, { issueOpen = false }) {
                    issues.forEach { DropdownMenuItem(text = { Text(it) }, onClick = { issue = it; issueOpen = false }) }
                }
            }
            LocationCard(t, location)
            Text(t.severity, fontWeight = FontWeight.Bold)
            listOf("Low", "Medium", "High").forEach { item ->
                Row(Modifier.fillMaxWidth().clickable { severity = item }, verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(severity == item, { severity = item })
                    Text(item)
                }
            }
            OutlinedTextField(desc, { if (it.length <= 200) desc = it }, Modifier.fillMaxWidth().height(120.dp), label = { Text(t.description) })
            Button({
                val loc = location
                when {
                    issue.isBlank() -> Unit
                    loc == null -> Toast.makeText(context, "Waiting for location", Toast.LENGTH_SHORT).show()
                    else -> reportVm.submit(Report(ticketId = ticketId(), issueType = issue, severity = severity, description = desc, imagePath = imagePath, latitude = loc.location.latitude, longitude = loc.location.longitude, address = loc.address))
                }
            }, Modifier.fillMaxWidth().height(54.dp), enabled = submitState !is ReportSubmitState.Loading) { Text(t.submit.uppercase()) }
        }
    }
}

@Composable
private fun LocationCard(t: Copy, location: LocationData?) {
    ElevatedCard {
        Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.LocationOn, null, tint = Orange)
            Column(Modifier.padding(start = 10.dp)) {
                Text(t.location, fontWeight = FontWeight.Bold)
                Text(location?.address ?: "Fetching location...", color = Color.Gray)
                location?.let { Text("Lat: %.5f, Lng: %.5f".format(it.location.latitude, it.location.longitude), color = Color.Gray) }
            }
        }
    }
}

private fun ticketId(): String = "TR${System.currentTimeMillis().toString().takeLast(8)}${(1000..9999).random()}"

@Composable
private fun ConfirmationScreen(t: Copy, ticketId: String, view: () -> Unit, home: () -> Unit) {
    val context = LocalContext.current
    Column(Modifier.fillMaxSize().padding(24.dp), Arrangement.Center, Alignment.CenterHorizontally) {
        Icon(Icons.Default.CheckCircle, null, Modifier.size(116.dp), tint = Green)
        Text("Report Submitted!", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = Blue)
        ElevatedCard(Modifier.fillMaxWidth().padding(vertical = 28.dp)) {
            Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Your Ticket ID")
                Text("#$ticketId", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = Blue)
                TextButton({
                    val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    cm.setPrimaryClip(ClipData.newPlainText("Ticket ID", ticketId))
                    Toast.makeText(context, "Ticket ID copied", Toast.LENGTH_SHORT).show()
                }) { Text("Copy ID") }
            }
        }
        Button(view, Modifier.fillMaxWidth().height(54.dp)) { Text("VIEW REPORT") }
        OutlinedButton(home, Modifier.fillMaxWidth().height(54.dp).padding(top = 8.dp)) { Text("GO TO HOME") }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ReportsScreen(t: Copy, back: () -> Unit, add: () -> Unit, detail: (String) -> Unit, vm: ReportViewModel = viewModel()) {
    var filter by remember { mutableStateOf("All") }
    val reports by vm.reports.collectAsState()
    LaunchedEffect(filter) { if (filter == "All") vm.observeAll() else vm.observeStatus(filter) }
    Scaffold(topBar = { TopAppBar(title = { Text(t.allReports) }, navigationIcon = { IconButton(back) { Icon(Icons.Default.ArrowBack, null) } }) }) { pad ->
        Column(Modifier.padding(pad).padding(12.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("All", "Pending", "In Progress", "Resolved").forEach { f ->
                    AssistChip(onClick = { filter = f }, label = { Text(f) }, border = null, enabled = true)
                }
            }
            if (reports.isEmpty()) {
                Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
                    Text("No reports found", fontWeight = FontWeight.Bold)
                    Button(add, Modifier.padding(top = 16.dp)) { Text(t.reportIssue) }
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) { items(reports) { ReportRow(it, detail) } }
            }
        }
    }
}

@Composable
private fun ReportRow(report: Report, detail: (String) -> Unit) {
    ElevatedCard(Modifier.fillMaxWidth().clickable { detail(report.ticketId) }) {
        Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(File(report.imagePath), null, Modifier.size(76.dp).clip(RoundedCornerShape(8.dp)), contentScale = ContentScale.Crop)
            Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
                Text(report.issueType, fontWeight = FontWeight.Bold)
                Text("#${report.ticketId}", color = Blue, fontWeight = FontWeight.SemiBold)
                Text(DateTimeUtils.getTimeAgo(report.timestamp), color = Color.Gray)
                Text(report.address, color = Color.Gray, maxLines = 1)
            }
            Text(report.status, color = statusColor(report.status), fontWeight = FontWeight.Bold)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ReportDetailScreen(t: Copy, ticketId: String, back: () -> Unit, vm: ReportViewModel = viewModel()) {
    val report by vm.getReport(ticketId).observeAsState()
    val context = LocalContext.current
    var askDelete by remember { mutableStateOf(false) }
    Scaffold(topBar = { TopAppBar(title = { Text("Report Detail") }, navigationIcon = { IconButton(back) { Icon(Icons.Default.ArrowBack, null) } }) }) { pad ->
        val r = report
        if (r == null) {
            Box(Modifier.fillMaxSize().padding(pad), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        } else {
            Column(Modifier.padding(pad).verticalScroll(rememberScrollState())) {
                AsyncImage(File(r.imagePath), null, Modifier.fillMaxWidth().height(280.dp), contentScale = ContentScale.Crop)
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text("#${r.ticketId}", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = Blue)
                    Text("Status: ${r.status}", color = statusColor(r.status), fontWeight = FontWeight.Bold)
                    Info("Issue Type", r.issueType)
                    Info("Severity", r.severity)
                    Info(t.location, "${r.address}\nLat: ${r.latitude}, Lng: ${r.longitude}")
                    if (r.description.isNotBlank()) Info(t.description, r.description)
                    Info("Reported On", DateTimeUtils.formatDateTime(r.timestamp))
                    MapPreview(r)
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedButton({
                            val text = "Namma-Raste Report\nTicket ID: #${r.ticketId}\nIssue: ${r.issueType}\nSeverity: ${r.severity}\nLocation: ${r.address}\nStatus: ${r.status}"
                            context.startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text), "Share Report"))
                        }, Modifier.weight(1f)) { Icon(Icons.Default.Share, null); Spacer(Modifier.width(6.dp)); Text(t.share) }
                        OutlinedButton({ askDelete = true }, Modifier.weight(1f)) { Icon(Icons.Default.Delete, null, tint = Red); Spacer(Modifier.width(6.dp)); Text(t.delete, color = Red) }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Pending", "In Progress", "Resolved").forEach { s -> AssistChip({ vm.updateStatus(r, s) }, label = { Text(s) }) }
                    }
                }
            }
        }
    }
    if (askDelete && report != null) {
        AlertDialog(
            onDismissRequest = { askDelete = false },
            title = { Text("Delete Report") },
            text = { Text("Are you sure you want to delete this report?") },
            confirmButton = { TextButton({ vm.delete(report!!); askDelete = false; back() }) { Text("Delete", color = Red) } },
            dismissButton = { TextButton({ askDelete = false }) { Text("Cancel") } }
        )
    }
}

@Composable
private fun Info(label: String, value: String) {
    Column {
        Text(label, color = Color.Gray, style = MaterialTheme.typography.labelMedium)
        Text(value, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun MapPreview(report: Report) {
    val point = LatLng(report.latitude, report.longitude)
    val camera = rememberCameraPositionState { position = CameraPosition.fromLatLngZoom(point, 15f) }
    Card(Modifier.fillMaxWidth().height(220.dp), shape = RoundedCornerShape(12.dp)) {
        GoogleMap(cameraPositionState = camera) {
            Marker(state = MarkerState(point), title = report.issueType, snippet = report.ticketId)
        }
    }
}

private fun statusColor(status: String) = when (status) {
    "Resolved" -> Green
    "In Progress" -> Orange
    else -> Red
}
