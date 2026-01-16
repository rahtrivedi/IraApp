package com.example.iraapp.ui.dashboard

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.iraapp.R
import com.example.iraapp.data.UserSettingsService
import android.media.MediaPlayer




class DashboardFragment : Fragment(R.layout.fragment_dashboard) {

    private lateinit var viewModel: DashboardViewModel
    private lateinit var adapter: TileAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1️⃣ RecyclerView
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)

        // 2️⃣ SharedPreferences → UserSettingsService
        val prefs = requireContext().getSharedPreferences("app_prefs", 0)
        val userSettingsService = UserSettingsService(requireContext())

        // 3️⃣ ViewModel with Factory
        val factory = DashboardViewModelFactory(userSettingsService)
        viewModel = ViewModelProvider(this, factory)[DashboardViewModel::class.java]

        // 4️⃣ Observe grid column count
        viewModel.tilesPerRow.observe(viewLifecycleOwner) { tilesPerRow ->
            recyclerView.layoutManager =
                GridLayoutManager(requireContext(), tilesPerRow)
        }

        // 5️⃣ Observe tiles (FULL DataItem list)
        viewModel.tiles.observe(viewLifecycleOwner) { items ->

            if (!::adapter.isInitialized) {
                adapter = TileAdapter(items)
                recyclerView.adapter = adapter
            } else {
                adapter.updateItems(items)
            }
        }
    }
}
