package com.example.iraapp.data

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.example.iraapp.model.DataItem



class DataService(private val context: Context) {

    private val prefs = context.getSharedPreferences("tiles_data", Context.MODE_PRIVATE)
    private val gson = Gson()
    private val KEY_TILES = "tiles"

    fun saveTiles(tiles: List<DataItem>) {
        val json = gson.toJson(tiles)
        prefs.edit().putString(KEY_TILES, json).apply()
    }

    fun loadTiles(): List<DataItem> {
        val json = prefs.getString(KEY_TILES, null) ?: return emptyList()

        val type = object : TypeToken<List<DataItem>>() {}.type
        @Suppress("UNCHECKED_CAST")
        return gson.fromJson(json, type) as List<DataItem>
    }
}
