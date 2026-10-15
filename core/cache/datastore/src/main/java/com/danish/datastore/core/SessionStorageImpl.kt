package com.danish.datastore.core

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

class SessionStorageImpl(private val context: Context): SessionStorage {
    override suspend fun saveTokens(accessToken: String, refreshToken: String) {
        context.sessionDataStore.edit {preferences ->
            preferences[ACCESS_TOKEN] = accessToken
            preferences[REFRESH_TOKEN] = refreshToken
        }
    }

    override suspend fun getAccessToken(): String? {
        return context.sessionDataStore.data.first()[ACCESS_TOKEN]
    }

    override suspend fun getRefreshToken(): String? {
        return context.sessionDataStore.data.first()[REFRESH_TOKEN]
    }

    override suspend fun clearTokens() {
        context.sessionDataStore.edit{preferences ->
            preferences.remove(ACCESS_TOKEN)
            preferences.remove(REFRESH_TOKEN)
        }
    }

    private companion object{
        val ACCESS_TOKEN = stringPreferencesKey("access_token")
        val REFRESH_TOKEN = stringPreferencesKey("refresh_token")
    }
}

private val Context.sessionDataStore by preferencesDataStore(name = "login_session")
