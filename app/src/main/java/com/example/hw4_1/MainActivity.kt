package com.example.hw4_1
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.MaterialTheme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CounterScreen()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CounterScreen(vm: CounterViewModel = viewModel()) {

    var showSettings by remember { mutableStateOf(false) }

    if (showSettings) {
        SettingsScreen(
            currentInterval = 3, // 下一步我们会从 ViewModel 里读
            onIntervalChange = { /* 下一步实现回传 */ },
            onBack = { showSettings = false }
        )
        return
    }

    val count by vm.count.collectAsStateWithLifecycle()
    val isAuto by vm.isAuto.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Counter") },
                actions = {
                    IconButton(onClick = { showSettings = true }) {
                        Text("⚙")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "Count: $count", style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(16.dp))
                Row {
                    Button(onClick = { vm.decrement() }) { Text("-1") }
                    Spacer(Modifier.width(8.dp))
                    Button(onClick = { vm.reset() }) { Text("Reset") }
                    Spacer(Modifier.width(8.dp))
                    Button(onClick = { vm.increment() }) { Text("+1") }
                }
                Spacer(Modifier.height(16.dp))
                Button(onClick = { vm.toggleAuto() }) {
                    Text(if (isAuto) "Auto mode: ON" else "Auto mode: OFF")
                }
            }
        }
    }
}
