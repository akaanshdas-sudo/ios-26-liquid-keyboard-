package com.iosglass.keyboard.settings

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class SettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("iOS Glass Keyboard Settings", style = MaterialTheme.typography.headlineMedium)
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        var blurIntensity by remember { mutableStateOf(25f) }
                        Text("Blur Intensity: ${blurIntensity.toInt()}")
                        Slider(
                            value = blurIntensity,
                            onValueChange = { blurIntensity = it },
                            valueRange = 0f..100f
                        )
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        var opacity by remember { mutableStateOf(0.5f) }
                        Text("Keyboard Opacity: ${(opacity * 100).toInt()}%")
                        Slider(
                            value = opacity,
                            onValueChange = { opacity = it },
                            valueRange = 0f..1f
                        )

                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Button(onClick = { /* Reset Logic */ }) {
                            Text("Reset to Defaults")
                        }
                    }
                }
            }
        }
    }
}
