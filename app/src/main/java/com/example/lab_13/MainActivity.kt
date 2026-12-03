package com.example.lab_13

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.lab13_animaciones.EjercicioFinal
import com.example.lab_13.ui.theme.Lab_13Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab_13Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    EjercicioFinal(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}