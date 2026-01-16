package com.example.iraapp.data

import android.content.Context
import com.google.gson.Gson
import com.example.iraapp.model.UserSettings

class UserSettingsService(private val context: Context) {

    private val prefs = context.getSharedPreferences("user_settings", Context.MODE_PRIVATE)
    private val gson = Gson()
    private val KEY_SETTINGS = "settings"

    fun saveSettings(settings: UserSettings) {
        val json = gson.toJson(settings)
        prefs.edit().putString(KEY_SETTINGS, json).apply()
    }

    fun loadSettings(): UserSettings {
        val json = prefs.getString(KEY_SETTINGS, null)
        return if (json != null) {
            gson.fromJson(json, UserSettings::class.java)
        } else {
            UserSettings() // default settings
        }
    }


}
