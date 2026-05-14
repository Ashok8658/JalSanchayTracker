package com.jalsanchay.tracker.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_prefs")

class UserPreferences(private val context: Context) {
    companion object {
        val ROOF_AREA = doublePreferencesKey("roof_area")
        val TANK_CAPACITY = doublePreferencesKey("tank_capacity")
        val RUNOFF_COEFFICIENT = doublePreferencesKey("runoff_coefficient")
        val SETUP_COMPLETED = booleanPreferencesKey("setup_completed")
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        val LOGGED_IN_USER_ID = intPreferencesKey("logged_in_user_id")
    }

    val roofArea: Flow<Double> = context.dataStore.data.map { it[ROOF_AREA] ?: 0.0 }
    val tankCapacity: Flow<Double> = context.dataStore.data.map { it[TANK_CAPACITY] ?: 0.0 }
    val runoffCoefficient: Flow<Double> = context.dataStore.data.map { it[RUNOFF_COEFFICIENT] ?: 0.8 }
    val setupCompleted: Flow<Boolean> = context.dataStore.data.map { it[SETUP_COMPLETED] ?: false }
    val isLoggedIn: Flow<Boolean> = context.dataStore.data.map { it[IS_LOGGED_IN] ?: false }
    val loggedInUserId: Flow<Int> = context.dataStore.data.map { it[LOGGED_IN_USER_ID] ?: -1 }

    suspend fun saveSetupData(area: Double, capacity: Double, runoff: Double) {
        context.dataStore.edit { prefs ->
            prefs[ROOF_AREA] = area
            prefs[TANK_CAPACITY] = capacity
            prefs[RUNOFF_COEFFICIENT] = runoff
            prefs[SETUP_COMPLETED] = true
        }
    }

    suspend fun saveLoginState(userId: Int, isLoggedIn: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[LOGGED_IN_USER_ID] = userId
            prefs[IS_LOGGED_IN] = isLoggedIn
        }
    }

    suspend fun clearLoginState() {
        context.dataStore.edit { prefs ->
            prefs[LOGGED_IN_USER_ID] = -1
            prefs[IS_LOGGED_IN] = false
        }
    }
}
