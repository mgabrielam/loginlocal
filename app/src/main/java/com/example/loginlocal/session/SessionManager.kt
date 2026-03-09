package com.example.loginlocal.session


import android.content.Context

class SessionManager(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_LOGGED_IN, false)

    fun saveSession(email: String, fullName: String) {
        prefs.edit()
            .putBoolean(KEY_LOGGED_IN, true)
            .putString(KEY_EMAIL, email)
            .putString(KEY_NAME, fullName)
            .apply()
    }

    fun getEmail(): String = prefs.getString(KEY_EMAIL, "") ?: ""
    fun getName(): String = prefs.getString(KEY_NAME, "") ?: ""

    fun logout() {
        prefs.edit().clear().apply()
    }

    companion object {
        private const val PREFS = "session_prefs"
        private const val KEY_LOGGED_IN = "logged_in"
        private const val KEY_EMAIL = "email"
        private const val KEY_NAME = "name"
    }
}