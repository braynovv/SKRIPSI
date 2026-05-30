package com.example.sipkitk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.sipkitk.navigation.AppNavHost
import com.example.sipkitk.ui.theme.SIPKITKTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SIPKITKTheme {
                AppNavHost()
            }
        }
    }
}
