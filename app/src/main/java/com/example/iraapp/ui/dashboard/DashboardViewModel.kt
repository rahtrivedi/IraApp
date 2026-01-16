package com.example.iraapp.ui.dashboard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.iraapp.data.SampleData
import com.example.iraapp.data.UserSettingsService
import com.example.iraapp.model.DataItem

class DashboardViewModel(
    private val userSettingsService: UserSettingsService
) : ViewModel() {

    private val _tiles = MutableLiveData<List<DataItem>>()
    val tiles: LiveData<List<DataItem>> = _tiles

    private val _tilesPerRow = MutableLiveData<Int>()
    val tilesPerRow: LiveData<Int> = _tilesPerRow

    init {
        // Load user settings
        val settings = userSettingsService.loadSettings()
        _tilesPerRow.value = settings.tilesPerRow

        // Load default tiles (SampleData)
        _tiles.value = SampleData.tiles
    }
}
