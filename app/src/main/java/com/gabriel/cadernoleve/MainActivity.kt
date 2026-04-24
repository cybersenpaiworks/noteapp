package com.gabriel.cadernoleve

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.gabriel.cadernoleve.ui.NotesApp
import com.gabriel.cadernoleve.ui.theme.CadernoLeveTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CadernoLeveTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    NotesApp()
                }
            }
        }
    }
}

