package com.hamid.satindress

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.hamid.satindress.ui.theme.SatindressTrackerTheme
import com.hamid.satindress.ui.screens.MainScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SatindressTrackerTheme {
                MainScreen()
            }
        }
    }
}
