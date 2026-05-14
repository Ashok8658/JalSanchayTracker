package com.jalsanchay.tracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.jalsanchay.tracker.data.RainfallDatabase
import com.jalsanchay.tracker.data.RainfallEntry
import com.jalsanchay.tracker.data.UserPreferences
import com.jalsanchay.tracker.data.WeatherApiService
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.temporal.ChronoUnit

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val database = RainfallDatabase.getDatabase(application)
    private val dao = database.rainfallDao()
    private val userPrefs = UserPreferences(application)

    val setupCompleted = userPrefs.setupCompleted.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), false
    )
    val roofArea = userPrefs.roofArea.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)
    val tankCapacity = userPrefs.tankCapacity.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)
    val runoffCoefficient = userPrefs.runoffCoefficient.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.8)

    val todayEpochDays = LocalDate.now().toEpochDay()
    
    val waterCollectedToday: StateFlow<Double> = dao.getWaterCollectedToday(todayEpochDays)
        .combine(userPrefs.tankCapacity) { collectedToday, _ ->
            collectedToday ?: 0.0
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val totalWaterCollected: StateFlow<Double> = dao.getTotalWaterCollected()
        .combine(userPrefs.tankCapacity) { total, _ ->
            total ?: 0.0
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val allEntries = dao.getAllEntries().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun saveSetup(area: Double, capacity: Double, runoff: Double = 0.8) {
        viewModelScope.launch {
            userPrefs.saveSetupData(area, capacity, runoff)
            // Add initial dummy data to populate the dashboard instead of showing 0s
            addRainfall(25.0) // 25mm of sample rainfall
            addRainfall(10.0) // 10mm of sample rainfall
        }
    }

    fun addRainfall(rainfallMm: Double) {
        viewModelScope.launch {
            val area = roofArea.value
            val runoff = runoffCoefficient.value
            
            // Formula: Water Collected (liters) = Roof Area × Rainfall × 0.0929 × Runoff Coefficient
            val waterCollected = area * rainfallMm * 0.0929 * runoff
            
            val entry = RainfallEntry(
                dateEpochDays = todayEpochDays,
                rainfallMm = rainfallMm,
                waterCollectedLiters = waterCollected
            )
            withContext(Dispatchers.IO) {
                dao.insert(entry)
            }
        }
    }

    fun fetchRainfallFromApi(latitude: Double = 28.6139, longitude: Double = 77.2090) { // Default to New Delhi
        viewModelScope.launch {
            try {
                val apiService = WeatherApiService.create()
                val response = apiService.getDailyPrecipitation(latitude, longitude)
                if (response.daily.precipitation_sum.isNotEmpty()) {
                    val todayRainfall = response.daily.precipitation_sum.last() // most recent day
                    if (todayRainfall > 0) {
                        addRainfall(todayRainfall)
                    }
                }
            } catch (e: Exception) {
                // Handle error (e.g., no internet)
                e.printStackTrace()
            }
        }
    }

    // --- Authentication Logic ---
    val isLoggedIn = userPrefs.isLoggedIn.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)
    val loggedInUserId = userPrefs.loggedInUserId.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), -1)
    
    private val userDao = database.userDao()

    suspend fun registerUser(name: String, mobile: String, email: String, passwordHash: String): Boolean {
        return withContext(Dispatchers.IO) {
            val existingUser = userDao.getUserByMobile(mobile)
            if (existingUser != null) {
                return@withContext false // User already exists
            }
            val user = com.jalsanchay.tracker.data.User(name = name, mobile = mobile, email = email, passwordHash = passwordHash)
            val id = userDao.insertUser(user)
            id > 0
        }
    }

    suspend fun loginUser(mobile: String, passwordHash: String): Boolean {
        return withContext(Dispatchers.IO) {
            val user = userDao.getUserByMobileAndPassword(mobile, passwordHash)
            if (user != null) {
                userPrefs.saveLoginState(user.id, true)
                true
            } else {
                false
            }
        }
    }

    suspend fun getLoggedInUser(): com.jalsanchay.tracker.data.User? {
        val id = loggedInUserId.value
        if (id != -1) {
            return withContext(Dispatchers.IO) { userDao.getUserById(id) }
        }
        return null
    }

    fun logout() {
        viewModelScope.launch {
            userPrefs.clearLoginState()
        }
    }
}
