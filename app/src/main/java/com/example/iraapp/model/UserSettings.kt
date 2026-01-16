package com.example.iraapp.model

import android.R

data class UserSettings(
    var tilesPerRow: Int = 2,
    var repeatMode: Boolean = false,
    var volume: Float = 1.0f,
    var speechRate: Float = 1.0f,
    var languagePreference: Language = Language.English,
    var theme: String = "light",
    var lastUsedItems: List<String> = emptyList(),
    var autoSpeak: Boolean = false,
    var accessibilityMode: Boolean = false,
    var backupEnabled: Boolean = false,
    var imageList: List<String> =emptyList()
)
