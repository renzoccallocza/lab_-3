package com.example.lab13_animaciones

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun EjercicioFinal(modifier: Modifier = Modifier) {
    var carril by remember { mutableIntStateOf(1) } // 0 = izquierda, 1 = centro, 2 = derecha
    var obstaculoCarril by remember { mutableIntStateOf(0) }
    val obstaculoY = remember { Animatable(-100f) }
    var vidas by remember { mutableIntStateOf(3) }
    var partida by remember { mutableIntStateOf(0) }
    var puntaje by remember { mutableIntStateOf(0) }
    var golpe by remember { mutableStateOf(false) }

    val posX by animateDpAsState(
        targetValue = (carril * 100).dp,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "posJugador"
    )

    val colorJugador by animateColorAsState(
        targetValue = if (golpe) Color.Red else Color(0xFF00E5FF),
        animationSpec = tween(150),
        label = "colorJugador"
    )

    LaunchedEffect(vidas) {
        if (vidas < 3) {
            golpe = true
            delay(300)
            golpe = false
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF1B1B2F))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Vidas: $vidas", color = Color.White)
            Row {
                Text("Puntos: ", color = Color.White)
                AnimatedContent(targetState = puntaje, label = "puntaje") { valor ->
                    Text("$valor", color = Color.White)
                }
            }
        }

        // Pista de 3 carriles (3 x 100dp)
        BoxWithConstraints(
            modifier = Modifier
                .weight(1f)
                .width(300.dp)
                .clipToBounds()
                .background(Color(0xFF2A2A40))
        ) {
            val alturaPista = maxHeight.value

            LaunchedEffect(alturaPista, partida) {
                val total = alturaPista + 100f
                val impacto = alturaPista - 174f
                val d1 = (2000 * (impacto + 100f) / total).toInt()
                val d2 = 2000 - d1

                while (vidas > 0) {
                    obstaculoCarril = (0..2).random()
                    obstaculoY.snapTo(-100f)
                    obstaculoY.animateTo(impacto, tween(d1, easing = LinearEasing))
                    if (carril == obstaculoCarril) vidas-- else puntaje++
                    obstaculoY.animateTo(alturaPista, tween(d2, easing = LinearEasing))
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
                    .background(colorJugador)
            )

            this@Column.AnimatedVisibility(
                visible = vidas <= 0,
                modifier = Modifier.align(Alignment.Center),
                enter = fadeIn(tween(600)) + scaleIn(tween(600)),
                exit = fadeOut(tween(300))
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xE6000000))
                        .padding(24.dp)
                ) {
                    Text("GAME OVER", color = Color.Red)
                    Button(onClick = { vidas = 3; puntaje = 0; partida++ }) {
                        Text("Reiniciar")
                    }
                }
            }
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
