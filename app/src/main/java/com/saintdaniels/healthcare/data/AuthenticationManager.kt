package com.saintdaniels.healthcare.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "auth_prefs")

class AuthenticationManager(private val context: Context) {
    private val isLoggedInKey = stringPreferencesKey("isLoggedIn")
    private val userEmailKey = stringPreferencesKey("userEmail")
    
    val isAuthenticated: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[isLoggedInKey] == "true" && preferences[userEmailKey] != null
    }
    
    val userEmail: Flow<String?> = context.dataStore.data.map { preferences ->
        preferences[userEmailKey]
    }
    
    suspend fun login(email: String, password: String): Boolean {
        return try {
            // Simulate API call - replace with actual authentication
            kotlinx.coroutines.delay(1000)
            
            context.dataStore.edit { preferences ->
                preferences[isLoggedInKey] = "true"
                preferences[userEmailKey] = email
            }
            true
        } catch (e: Exception) {
            false
        }
    }
    
    suspend fun loginWithGoogle(): Boolean {
        return try {
            // Implement Google Sign-In
            kotlinx.coroutines.delay(1000)
            
            val demoEmail = "user@example.com"
            context.dataStore.edit { preferences ->
                preferences[isLoggedInKey] = "true"
                preferences[userEmailKey] = demoEmail
            }
            true
        } catch (e: Exception) {
            false
        }
    }
    
    suspend fun logout() {
        context.dataStore.edit { preferences ->
            preferences.remove(isLoggedInKey)
            preferences.remove(userEmailKey)
        }
    }
}

