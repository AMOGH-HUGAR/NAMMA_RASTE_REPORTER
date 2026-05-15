package com.nammaraste.reporter

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Update

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "full_name") val fullName: String,
    val email: String,
    val phone: String,
    val password: String,
    @ColumnInfo(name = "is_logged_in") val isLoggedIn: Boolean = false,
    @ColumnInfo(name = "created_at") val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "reports")
data class Report(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "ticket_id") val ticketId: String,
    @ColumnInfo(name = "user_id") val userId: Long = 1,
    @ColumnInfo(name = "issue_type") val issueType: String,
    val severity: String,
    val description: String = "",
    @ColumnInfo(name = "image_path") val imagePath: String,
    val latitude: Double,
    val longitude: Double,
    val address: String,
    val status: String = "Pending",
    val timestamp: Long = System.currentTimeMillis(),
    val synced: Boolean = false
)

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User): Long

    @Update
    suspend fun updateUser(user: User)

    @Query("SELECT * FROM users WHERE email = :email AND password = :password LIMIT 1")
    suspend fun login(email: String, password: String): User?

    @Query("SELECT * FROM users WHERE is_logged_in = 1 LIMIT 1")
    fun getCurrentUser(): LiveData<User?>

    @Query("SELECT * FROM users WHERE is_logged_in = 1 LIMIT 1")
    suspend fun getLoggedInUserNow(): User?

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): User?

    @Query("UPDATE users SET is_logged_in = 0")
    suspend fun logoutAllUsers()

    @Query("UPDATE users SET is_logged_in = 1 WHERE id = :userId")
    suspend fun setUserLoggedIn(userId: Long)
}

@Dao
interface ReportDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReport(report: Report): Long

    @Update
    suspend fun updateReport(report: Report)

    @Delete
    suspend fun deleteReport(report: Report)

    @Query("SELECT * FROM reports ORDER BY timestamp DESC")
    fun getAllReports(): LiveData<List<Report>>

    @Query("SELECT * FROM reports WHERE ticket_id = :ticketId LIMIT 1")
    fun getReportByTicketId(ticketId: String): LiveData<Report?>

    @Query("SELECT * FROM reports WHERE status = :status ORDER BY timestamp DESC")
    fun getReportsByStatus(status: String): LiveData<List<Report>>

    @Query("SELECT * FROM reports ORDER BY timestamp DESC LIMIT :limit")
    fun getRecentReports(limit: Int): LiveData<List<Report>>

    @Query("SELECT COUNT(*) FROM reports")
    fun getTotalReportsCount(): LiveData<Int>

    @Query("SELECT COUNT(*) FROM reports WHERE status = :status")
    fun getReportsCountByStatus(status: String): LiveData<Int>
}

@Database(entities = [User::class, Report::class], version = 1, exportSchema = false)
abstract class NammaRasteDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun reportDao(): ReportDao

    companion object {
        @Volatile private var instance: NammaRasteDatabase? = null

        fun getDatabase(context: Context): NammaRasteDatabase {
            return instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    NammaRasteDatabase::class.java,
                    "namma_raste_database"
                ).fallbackToDestructiveMigration().build().also { instance = it }
            }
        }
    }
}

class UserRepository(private val userDao: UserDao) {
    fun getCurrentUser(): LiveData<User?> = userDao.getCurrentUser()

    suspend fun login(email: String, password: String): User? {
        val user = userDao.login(email, password)
        if (user != null) {
            userDao.logoutAllUsers()
            userDao.setUserLoggedIn(user.id)
        }
        return user
    }

    suspend fun signUp(user: User): Long {
        if (userDao.getUserByEmail(user.email) != null) error("User with this email already exists")
        userDao.logoutAllUsers()
        return userDao.insertUser(user.copy(isLoggedIn = true))
    }

    suspend fun logout() = userDao.logoutAllUsers()

    suspend fun isUserLoggedIn(): Boolean = userDao.getLoggedInUserNow() != null
}

class ReportRepository(private val reportDao: ReportDao) {
    fun getAllReports(): LiveData<List<Report>> = reportDao.getAllReports()
    fun getReportsByStatus(status: String): LiveData<List<Report>> = reportDao.getReportsByStatus(status)
    fun getRecentReports(limit: Int): LiveData<List<Report>> = reportDao.getRecentReports(limit)
    fun getReportByTicketId(ticketId: String): LiveData<Report?> = reportDao.getReportByTicketId(ticketId)
    fun getTotalReportsCount(): LiveData<Int> = reportDao.getTotalReportsCount()
    fun getPendingReportsCount(): LiveData<Int> = reportDao.getReportsCountByStatus("Pending")
    fun getResolvedReportsCount(): LiveData<Int> = reportDao.getReportsCountByStatus("Resolved")
    suspend fun submitReport(report: Report): Long = reportDao.insertReport(report)
    suspend fun updateReport(report: Report) = reportDao.updateReport(report)
    suspend fun deleteReport(report: Report) = reportDao.deleteReport(report)
}
