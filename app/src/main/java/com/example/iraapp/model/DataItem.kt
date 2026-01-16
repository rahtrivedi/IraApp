package com.example.iraapp.model

data class DataItem(
    val id: String,
    val name: String,
    val language: Language,
    val voiceName: String? = null,       // Optional
    val pictureUri: String,               // Image resource URI or path
    val createdOn: Long,                  // Timestamp in ms

    val category: String? = null,
    val audioFileUri: String? = null,    // Optional prerecorded audio path
    var favorite: Boolean = false
)

enum class Language {
    English,
    German,
    Hindi
}
