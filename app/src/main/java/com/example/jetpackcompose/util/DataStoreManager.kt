package com.example.jetpackcompose.util

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object EncryptedPrefsManager {

    private const val FILE_NAME = "encrypted_prefs"

    private const val LOGIN_KEY = "is_logged_in"
    private const val USERNAME_KEY = "username"
    private const val PASSWORD_KEY = "password"

    // Helper to get EncryptedSharedPreferences instance
    private fun getEncryptedPrefs(context: Context) =
        EncryptedSharedPreferences.create(
            FILE_NAME,
            MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC),
            context,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )

    suspend fun setLoginState(context: Context, isLoggedIn: Boolean) {
        withContext(Dispatchers.IO) {
            val prefs = getEncryptedPrefs(context)
            prefs.edit().putBoolean(LOGIN_KEY, isLoggedIn).apply()
        }
    }

    suspend fun getLoginState(context: Context): Boolean {
        return withContext(Dispatchers.IO) {
            val prefs = getEncryptedPrefs(context)
            prefs.getBoolean(LOGIN_KEY, false)
        }
    }

    suspend fun saveCredentials(context: Context, username: String, password: String) {
        withContext(Dispatchers.IO) {
            val prefs = getEncryptedPrefs(context)
            prefs.edit().apply {
                putString(USERNAME_KEY, username)
                putString(PASSWORD_KEY, password)
                apply()
            }
        }
    }

    suspend fun getUserName(context: Context): String? {
        return withContext(Dispatchers.IO) {
            val prefs = getEncryptedPrefs(context)
            prefs.getString(USERNAME_KEY, null)
        }
    }

    suspend fun getPassword(context: Context): String? {
        return withContext(Dispatchers.IO) {
            val prefs = getEncryptedPrefs(context)
            prefs.getString(PASSWORD_KEY, null)
        }
    }

    suspend fun clearCredentials(context: Context) {
        withContext(Dispatchers.IO) {
            val prefs = getEncryptedPrefs(context)
            prefs.edit().clear().apply()
        }
    }
}
