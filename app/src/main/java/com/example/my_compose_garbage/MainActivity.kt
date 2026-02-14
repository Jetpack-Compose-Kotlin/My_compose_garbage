package com.example.my_compose_garbage

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import com.example.my_compose_garbage.navigation.GarbageAppNavHost
import com.example.my_compose_garbage.ui.GarbageApp
import com.example.my_compose_garbage.ui.theme.My_compose_garbageTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            My_compose_garbageTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GarbageApp(
                        modifier = Modifier
                        .padding(innerPadding)
                    )
                }
            }
        }
    }
}


