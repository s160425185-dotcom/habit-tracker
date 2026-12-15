package com.example.habittracker.util

import android.content.Context

class SessionManager(context: Context) {

    private val prefs = context.applicationContext
        .getSharedPreferences("habit_session", Context.MODE_PRIVATE)

    fun saveLogin(username: String) {
        prefs.edit().putString(KEY_USERNAME, username).apply()
    }

    fun isLoggedIn(): Boolean = prefs.getString(KEY_USERNAME, null) != null

    fun logout() {
        prefs.edit().remove(KEY_USERNAME).apply()
    }

    companion object {
        private const val KEY_USERNAME = "username"
    }
}
