package com.example.iraapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.iraapp.ui.dashboard.DashboardFragment

class MainActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, DashboardFragment())
                .commit()
        }
    }
}


