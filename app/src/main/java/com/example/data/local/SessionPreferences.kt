package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.routeSessionDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "route_session_prefs",
)

data class RouteSession(
    val token: String,
    val name: String,
    val email: String,
    val role: String,
    val phone: String = "",
)

class SessionPreferences(private val context: Context) {
    private val tokenKey = stringPreferencesKey("auth_token")
    private val nameKey = stringPreferencesKey("user_name")
    private val emailKey = stringPreferencesKey("user_email")
    private val roleKey = stringPreferencesKey("user_role")
    private val phoneKey = stringPreferencesKey("user_phone")

    val activeSession: Flow<RouteSession?> = context.routeSessionDataStore.data.map { prefs ->
        val token = prefs[tokenKey]
        val email = prefs[emailKey]
        val name = prefs[nameKey]
        if (token.isNullOrBlank() || email.isNullOrBlank() || name.isNullOrBlank()) {
            null
        } else {
            RouteSession(
                token = token,
                name = name,
                email = email,
                role = prefs[roleKey].orEmpty(),
                phone = prefs[phoneKey].orEmpty(),
            )
        }
    }

    suspend fun saveSession(session: RouteSession) {
        context.routeSessionDataStore.edit { prefs ->
            prefs[tokenKey] = session.token
            prefs[nameKey] = session.name
            prefs[emailKey] = session.email
            prefs[roleKey] = session.role
            prefs[phoneKey] = session.phone
        }
    }

    suspend fun clearSession() {
        context.routeSessionDataStore.edit { prefs ->
            prefs.remove(tokenKey)
            prefs.remove(nameKey)
            prefs.remove(emailKey)
            prefs.remove(roleKey)
            prefs.remove(phoneKey)
        }
    }
}
