package com.example.uniearn

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("UniEarnSession", Context.MODE_PRIVATE)

    companion object {
        const val KEY_IS_LOGGED_IN = "isLoggedIn"
        const val KEY_EMAIL = "userEmail"
        const val KEY_NAME = "userName"
    }

    // Save login session
    fun saveLoginSession(email: String, name: String) {
        prefs.edit()
            .putBoolean(KEY_IS_LOGGED_IN, true)
            .putString(KEY_EMAIL, email)
            .putString(KEY_NAME, name)
            .apply()
    }

    // Check if user is logged in
    fun isLoggedIn(): Boolean {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    // Get stored email
    fun getEmail(): String {
        return prefs.getString(KEY_EMAIL, "") ?: ""
    }

    // Get stored name
    fun getName(): String {
        return prefs.getString(KEY_NAME, "User") ?: "User"
    }

    // Clear session on logout
    fun clearSession() {
        prefs.edit().clear().apply()
    }
}