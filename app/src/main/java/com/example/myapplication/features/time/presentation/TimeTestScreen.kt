package com.example.myapplication.features.time.presentation

import android.os.SystemClock
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun TimeTestScreen() {

    // Hora sistema
    var sysTime by remember { mutableStateOf("--:--:--") }
    var elapsed by remember { mutableLongStateOf(SystemClock.elapsedRealtime()) }

    LaunchedEffect(Unit) {
        while (true) {
            sysTime = getSystemTime()
            elapsed = SystemClock.elapsedRealtime()
            delay(1000)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Prueba de Hora Sincronizada", style = MaterialTheme.typography.headlineSmall)

        // Hora sistema
        Card {
            Column(
                Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Hora del Sistema")
                Text(sysTime, fontSize = 32.sp, fontFamily = FontFamily.Monospace)
            }
        }

        // Hora sincronizada
        Card {
            Column(
                Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Hora Sincronizada (Servidor)")
                SyncedTimeDisplay()
            }
        }

        // ElapsedRealtime
        Card {
            Column(
                Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("ElapsedRealtime (ms)")
                Text("$elapsed", fontFamily = FontFamily.Monospace)
            }
        }
    }
}

private fun getSystemTime(): String {
    val f = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
    return f.format(Date(System.currentTimeMillis()))
}
