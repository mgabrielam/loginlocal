package com.example.loginlocal.data


import android.content.Context
import java.security.MessageDigest

class UserStore(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_USERS, Context.MODE_PRIVATE)

    fun userExists(email: String): Boolean = prefs.contains(email)

    fun register(email: String, password: String, fullName: String): Boolean {
        if (userExists(email)) return false
        val hash = sha256(password)
        prefs.edit().putString(email, "$hash|$fullName").apply()
        return true
    }

    fun login(email: String, password: String): User? {
        val record = prefs.getString(email, null) ?: return null
        val parts = record.split("|")
        if (parts.size < 2) return null

        val savedHash = parts[0]
        val name = parts[1]
        val inputHash = sha256(password)

        return if (savedHash == inputHash) User(email, name) else null
    }

    private fun sha256(input: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(input.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }

    companion object {
        private const val PREFS_USERS = "users_prefs"
    }
}