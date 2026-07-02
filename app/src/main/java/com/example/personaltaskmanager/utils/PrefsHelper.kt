package com.example.personaltaskmanager.utils

import android.content.Context

class PrefsHelper(context: Context) {

    private val prefs = context.getSharedPreferences("TaskManagerPrefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_LOGGED_IN = "isLoggedIn"
        private const val KEY_USERNAME  = "username"
    }

    fun login(username: String) {
        prefs.edit()
            .putBoolean(KEY_LOGGED_IN, true)
            .putString(KEY_USERNAME, username)
            .apply()
    }

    fun isLoggedIn()  = prefs.getBoolean(KEY_LOGGED_IN, false)
    fun getUsername() = prefs.getString(KEY_USERNAME, "User") ?: "User"

    fun logout() = prefs.edit().clear().apply()
}