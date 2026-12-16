
package com.freefire.levelup

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LevelUpApp() }
    }
}

@Composable
fun LevelUpApp() {
    var account by remember { mutableStateOf("") }
    var level by remember { mutableIntStateOf(1) }
    var xp by remember { mutableIntStateOf(0) }
    var running by remember { mutableStateOf(false) }

    val red = Color(0xFFFF3030)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF101010))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("FREE FIRE", color = red, fontSize = 30.sp)
        Text("LEVEL UP BOT", color = Color.White, fontSize = 24.sp)

        Spacer(Modifier.height(30.dp))

        OutlinedTextField(
            value = account,
            onValueChange = { account = it },
            label = { Text("Nome da conta") },
            singleLine = true
        )

        Spacer(Modifier.height(30.dp))

        Text("NÍVEL $level", color = Color.White, fontSize = 32.sp)
        Text("$xp XP", color = red, fontSize = 22.sp)

        LinearProgressIndicator(
            progress = { xp / 1000f },
            color = red,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(25.dp))

        Button(
            onClick = { running = !running },
            colors = ButtonDefaults.buttonColors(
                containerColor = red
            )
        ) {
            Text(if (running) "PARAR" else "INICIAR")
        }

        Spacer(Modifier.height(12.dp))

        Button(
            enabled = running,
            onClick = {
                xp += 100
                if (xp >= 1000) {
                    level += 1
                    xp -= 1000
                }
            }
        ) {
            Text("+100 XP")
        }

        Spacer(Modifier.height(12.dp))

        OutlinedButton(onClick = {
            xp = 0
            level = 1
            running = false
        }) {
            Text("REINICIAR")
        }

        Spacer(Modifier.weight(1f))

        Text(
            "GERENCIADOR DE XP",
            color = Color.Gray,
            fontSize = 12.sp
        )
    }
}
