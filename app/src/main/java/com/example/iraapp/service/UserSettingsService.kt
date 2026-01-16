package com.example.iraapp.service

import android.content.Context
import android.content.SharedPreferences
import com.example.iraapp.model.UserSettings
import com.google.gson.Gson

class UserSettingsService(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("user_settings", Context.MODE_PRIVATE)
    private val gson = Gson()

    fun saveSettings(settings: UserSettings) {
        val json = gson.toJson(settings)
        prefs.edit().putString("settings_json", json).apply()
    }

    fun loadSettings(): UserSettings {
        val json = prefs.getString("settings_json", null)
        return if (json.isNullOrEmpty()) {
            UserSettings() // return default
        } else {
            gson.fromJson(json, UserSettings::class.java)
        }
    }
}
