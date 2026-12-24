package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.data.local.BprDatabase
import com.example.data.local.BprOrderRepository
import com.example.ui.BprApp
import com.example.ui.state.BprViewModel
import com.example.ui.state.BprViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.parseColor("#17171D"))
        )

        val database = BprDatabase.getInstance(applicationContext)
        val repository = BprOrderRepository(database.bprDao(), applicationContext)
        val viewModel = ViewModelProvider(
            this,
            BprViewModelFactory(repository)
        )[BprViewModel::class.java]

        setContent {
            BprApp(viewModel = viewModel)
        }
    }
}
