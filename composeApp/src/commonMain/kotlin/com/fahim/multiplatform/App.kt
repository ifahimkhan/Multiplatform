package com.fahim.multiplatform

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fahim.multiplatform.component.AnimatedCounter

@Composable
@Preview
fun App() {
    MaterialTheme {
        CounterScreen()
    }
}

@Composable
fun CounterScreen() {
    var count by remember { mutableStateOf(0) }

    val animatedCount by animateIntAsState(
        targetValue = count,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "counter"
    )


    // Pulsing scale animation triggered on each count change
    var pulseKey by remember { mutableStateOf(0) }
    val pulse = remember { Animatable(1f) }
    LaunchedEffect(pulseKey) {
        if (pulseKey > 0) {
            pulse.animateTo(1.18f, spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessHigh))
            pulse.animateTo(1f, spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium))
        }
    }

    // Background gradient shifts with count
    val topColor by animateColorAsState(
        targetValue = when {
            count < 0  -> Color(0xFF1A0533)
            count == 0 -> Color(0xFF0D1B4B)
            count < 10 -> Color(0xFF003322)
            count < 50 -> Color(0xFF1A2200)
            else       -> Color(0xFF4A1000)
        },
        animationSpec = tween(600),
        label = "topColor"
    )
    val bottomColor by animateColorAsState(
        targetValue = when {
            count < 0  -> Color(0xFF6B00B3)
            count == 0 -> Color(0xFF1565C0)
            count < 10 -> Color(0xFF00897B)
            count < 50 -> Color(0xFF558B2F)
            else       -> Color(0xFFE65100)
        },
        animationSpec = tween(600),
        label = "bottomColor"
    )

    val statusText = when {
        count < 0  -> "Going negative!"
        count == 0 -> "Tap + to start counting"
        count < 10 -> "Just getting started…"
        count < 50 -> "Keep going!"
        count < 100 -> "Almost there!"
        else       -> "On fire!"
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(topColor, bottomColor)))
            .safeContentPadding(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(40.dp)
        ) {

            // Title
            Text(
                text = "C O U N T E R",
                color = Color.White.copy(alpha = 0.65f),
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 5.sp
            )

            // Circular counter display
            Box(
                modifier = Modifier
                    .size(220.dp)
                    .scale(pulse.value)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                // Outer ring
                Box(
                    modifier = Modifier
                        .size(200.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.08f)),
                    contentAlignment = Alignment.Center
                ) {
                    AnimatedCounter(
                        targetValue =
                            count,
                        color = Color.White,
                        style = MaterialTheme.typography.displayLarge
                    )
                }
            }

            // Status label
            Text(
                text = statusText,
                color = Color.White.copy(alpha = 0.55f),
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium
            )

            // Control buttons
            Row(
                horizontalArrangement = Arrangement.spacedBy(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Decrement
                FilledTonalButton(
                    onClick = {
                        count--
                        pulseKey++
                    },
                    modifier = Modifier.size(64.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = Color.White.copy(alpha = 0.18f),
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text("−", fontSize = 30.sp, fontWeight = FontWeight.Thin)
                }

                // Increment (prominent)
                Button(
                    onClick = {
                        count++
                        pulseKey++
                    },
                    modifier = Modifier.size(84.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = bottomColor
                    ),
                    contentPadding = PaddingValues(0.dp),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 8.dp,
                        pressedElevation = 2.dp
                    )
                ) {
                    Text("+", fontSize = 40.sp, fontWeight = FontWeight.Bold)
                }

                // Reset
                FilledTonalButton(
                    onClick = {
                        count = 0
                        pulseKey++
                    },
                    modifier = Modifier.size(64.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = Color.White.copy(alpha = 0.18f),
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text("↺", fontSize = 24.sp)
                }
            }
        }
    }
}
