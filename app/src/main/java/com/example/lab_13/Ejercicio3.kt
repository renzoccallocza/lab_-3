package com.example.lab13_animaciones

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun Ejercicio3(modifier: Modifier) {
    var activo by remember { mutableStateOf(false) }

    val tamano by animateDpAsState(
        targetValue = if (activo) 200.dp else 100.dp,
        animationSpec = tween(durationMillis = 800),
        label = "tamano"
    )
    val posX by animateDpAsState(
        targetValue = if (activo) 50.dp else 0.dp,
        animationSpec = tween(durationMillis = 800),
        label = "posX"
    )
    val posY by animateDpAsState(
        targetValue = if (activo) 80.dp else 0.dp,
        animationSpec = tween(durationMillis = 800),
        label = "posY"
    )

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = { activo = !activo }) {
            Text("Mover y cambiar tamaño")
        }

        Spacer(Modifier.height(24.dp))

        Box(
            modifier = Modifier
                .offset(x = posX, y = posY)
                .size(tamano)
                .background(Color(0xFFFF5722))
        )
    }
}