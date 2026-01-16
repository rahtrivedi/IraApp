package com.example.iraapp.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.iraapp.data.UserSettingsService

class DashboardViewModelFactory(
    private val userSettingsService: UserSettingsService
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DashboardViewModel::class.java)) {
            return DashboardViewModel(userSettingsService) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
