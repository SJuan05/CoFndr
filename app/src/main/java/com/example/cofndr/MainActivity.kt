package com.example.cofndr

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.cofndr.ui.navigation.CoFndrApp
import com.example.cofndr.ui.theme.CoFndrTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CoFndrTheme {
                CoFndrApp()
            }
        }
    }
}
