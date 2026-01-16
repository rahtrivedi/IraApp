package com.example.iraapp.service

import android.content.Context
import com.example.iraapp.model.DataItem
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.File

class DataService(private val context: Context) {

    private val fileName = "tiles_data.json"
    private val gson = Gson()

    // Load tiles from JSON file
    fun loadTiles(): List<DataItem> {
        val file = File(context.filesDir, fileName)
        if (!file.exists()) return emptyList()

        val json = file.readText()
        val type = object : TypeToken<List<DataItem>>() {}.type
        return gson.fromJson(json, type) ?: emptyList()
    }

    // Save tiles to JSON file
    fun saveTiles(tiles: List<DataItem>) {
        val file = File(context.filesDir, fileName)
        val json = gson.toJson(tiles)
        file.writeText(json)
    }

    // Add or update a tile
    fun addOrUpdateTile(tile: DataItem) {
        val tiles = loadTiles().toMutableList()
        val index = tiles.indexOfFirst { it.id == tile.id }
        if (index >= 0) {
            tiles[index] = tile
        } else {
            tiles.add(tile)
        }
        saveTiles(tiles)
    }
}
