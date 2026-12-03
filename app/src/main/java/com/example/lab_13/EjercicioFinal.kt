package com.example.lab13_animaciones

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun EjercicioFinal(modifier: Modifier) {
    var carril by remember { mutableIntStateOf(1) } // 0 = izquierda, 1 = centro, 2 = derecha
    var obstaculoCarril by remember { mutableIntStateOf(0) }
    val obstaculoY = remember { Animatable(-100f) }

    val posX by animateDpAsState(
        targetValue = (carril * 100).dp,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "posJugador"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1B1B2F))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Pista de 3 carriles (3 x 100dp)
        BoxWithConstraints(
            modifier = Modifier
                .weight(1f)
                .width(300.dp)
                .clipToBounds()
                .background(Color(0xFF2A2A40))
        ) {
            val alturaPista = maxHeight.value

            // Bucle del obstáculo: cae, reaparece arriba en otro carril
            LaunchedEffect(alturaPista) {
                while (true) {
                    obstaculoCarril = (0..2).random()
                    obstaculoY.snapTo(-100f)
                    obstaculoY.animateTo(
                        targetValue = alturaPista,
                        animationSpec = tween(durationMillis = 2000, easing = LinearEasing)
                    )
                }
            }

            // Obstáculo
            Box(
                modifier = Modifier
                    .offset(x = (obstaculoCarril * 100).dp, y = obstaculoY.value.dp)
                    .size(100.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFFFF1744))
            )

            // Jugador
            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .offset(x = posX, y = (-24).dp)
                    .size(100.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFF00E5FF))
            )
        }

        // Controles
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { carril = (carril - 1).coerceAtLeast(0) }) {
                Text("← Izquierda")
            }
            Button(onClick = { carril = (carril + 1).coerceAtMost(2) }) {
                Text("Derecha →")
            }
        }
    }
}