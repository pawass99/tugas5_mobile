package com.example.task_5_mobile.data.session

import android.content.Context

class SessionManager(context: Context) {
    private val preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun saveSession(token: String, userName: String) {
        preferences.edit()
            .putString(KEY_TOKEN, token)
            .putString(KEY_USER_NAME, userName)
            .apply()
    }

    fun getToken(): String? = preferences.getString(KEY_TOKEN, null)

    fun getUserName(): String = preferences.getString(KEY_USER_NAME, "") ?: ""

    fun isLoggedIn(): Boolean = !getToken().isNullOrBlank()

    fun clearSession() {
        preferences.edit().clear().apply()
    }

    private companion object {
        const val PREF_NAME = "login_session"
        const val KEY_TOKEN = "token"
        const val KEY_USER_NAME = "user_name"
    }
}
