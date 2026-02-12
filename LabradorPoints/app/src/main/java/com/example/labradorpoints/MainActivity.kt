package com.example.labradorpoints

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.labradorpoints.ui.theme.LabradorPointsTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LabradorPointsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Points(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Points( modifier: Modifier = Modifier) {
    var input : String by remember { mutableStateOf("") }
    var points : Int by remember  {mutableIntStateOf(0) }
    val number = input.toIntOrNull() ?: 0
    val progress = (points / 1000f).coerceIn(0f, 1f)


    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Labrador points: $points",
            style = MaterialTheme.typography.titleLarge
        )

        OutlinedTextField(
            value = input,
            onValueChange = { input = it.filter { c -> c.isDigit() } },
            label = { Text("Enter number") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)

        ) {
            Button(onClick = { points += number }) {
                Text("+")
            }

            Button(onClick = { points -= number }) {
                Text("-")
            }
        }
        Image(
            painter = painterResource(id = R.drawable.dog),
            contentDescription = "Bottom image",
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
        )
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
        )
        if (points >= 1000) {
            Text(
                text = "🎉 Yay! You reached 1000 points!",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            ConfettiEffect()
        }
    }
}
@Composable
fun ConfettiEffect() {
    val confettiCount = 25

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        repeat(confettiCount) { index ->
            ConfettiParticle(delay = index * 60)
        }
    }
}

@Composable
fun ConfettiParticle(delay: Int) {
    val startY = remember { -50f }
    val endY = 1500f

    val offsetY = remember { Animatable(startY) }

    LaunchedEffect(Unit) {
        delay(delay.toLong())
        offsetY.animateTo(
            targetValue = endY,
            animationSpec = tween(
                durationMillis = 3000,
                easing = LinearEasing
            )
        )
    }

    Text(
        text = " ",
        fontSize = 22.sp,
        modifier = Modifier.offset(
            x = (0..350).random().dp,
            y = offsetY.value.dp
        )
    )
}


@Preview(showBackground = true)
@Composable
fun PointsPreview() {
    LabradorPointsTheme {
        Points()
    }
}