package com.example.wargame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { CardWar() } }
    }
}

@Composable
fun CardWar() {
    // Cards are numbered 0 to 51
    var playerCard by rememberSaveable { mutableIntStateOf(0) }
    var cpuCard by rememberSaveable { mutableIntStateOf(14) }
    var playerScore by rememberSaveable { mutableIntStateOf(0) }
    var cpuScore by rememberSaveable { mutableIntStateOf(0) }

    fun deal() {
        // Pick two different cards
        val cards = (0 until 52).shuffled()
        playerCard = cards[0]
        cpuCard = cards[1]

        // Higher rank wins, a tie gives no point
        if (playerCard % 13 > cpuCard % 13) playerScore++
        else if (cpuCard % 13 > playerCard % 13) cpuScore++
    }

    Column(
        // Change the background colour here
        modifier = Modifier.fillMaxSize().background(Color(0xFF142147)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(40.dp, Alignment.CenterVertically)
    ) {
        Text("Card War", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Bold)

        Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            PlayingCard(playerCard)
            PlayingCard(cpuCard)
        }

        Button(
            onClick = { deal() },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9500))
        ) {
            Text("Deal", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        }

        Row(horizontalArrangement = Arrangement.spacedBy(80.dp)) {
            Score("Player", playerScore)
            Score("CPU", cpuScore)
        }
    }
}

@Composable
fun PlayingCard(number: Int) {
    val ranks = listOf("2","3","4","5","6","7","8","9","10","J","Q","K","A")
    val suits = listOf("\u2660\uFE0E", "\u2665\uFE0E", "\u2666\uFE0E", "\u2663\uFE0E")
    val suit = number / 13
    val color = if (suit == 1 || suit == 2) Color.Red else Color.Black

    Column(
        modifier = Modifier
            .size(130.dp, 190.dp)   // card size
            .background(Color.White, RoundedCornerShape(12.dp)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(ranks[number % 13], color = color, fontSize = 48.sp, fontWeight = FontWeight.Bold)
        Text(suits[suit], color = color, fontSize = 48.sp)
    }
}

@Composable
fun Score(name: String, points: Int) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(name, color = Color.White, fontSize = 18.sp)
        Text("$points", color = Color.White, fontSize = 34.sp)
    }
}
