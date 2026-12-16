package com.repo2apk.port.localai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF10B981),
                    secondary = Color(0xFF3B82F6),
                    background = Color(0xFFF9FAFB),
                    surface = Color.White
                )
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LocalAIApp()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocalAIApp() {
    var selectedTab by remember { mutableStateOf(0) }
    var ramGb by remember { mutableStateOf(16f) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Free Local AI Dashboard", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White
                )
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Build, contentDescription = null) },
                    label = { Text("Hardware") },
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Star, contentDescription = null) },
                    label = { Text("Savings") },
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.CheckCircle, contentDescription = null) },
                    label = { Text("Stack") },
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 }
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (selectedTab) {
                0 -> HardwareSelectorTab(ramGb, onRamChanged = { ramGb = it })
                1 -> SavingsCalculatorTab()
                2 -> StackOverviewTab()
            }
        }
    }
}

@Composable
fun HardwareSelectorTab(ramGb: Float, onRamChanged: (Float) -> Unit) {
    val modelInfo = when {
        ramGb < 12 -> "Phi-4 Mini (Fast chat, basic tasks)"
        ramGb < 24 -> "Llama 3.1 8B (Full quality, all tasks)"
        ramGb < 48 -> "Qwen3 32B (Near-frontier quality)"
        else -> "Llama 3.1 70B (Maximum capability)"
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Detect Your Hardware", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Select your laptop or PC RAM to find the best local AI model automatically.")
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("RAM: ${ramGb.toInt()} GB", fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.primary)
                    Slider(
                        value = ramGb,
                        onValueChange = onRamChanged,
                        valueRange = 6f..64f,
                        steps = 5
                    )
                }
            }
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE6F4EA)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF137333))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Recommended Model", fontWeight = FontWeight.Bold, color = Color(0xFF137333))
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(modelInfo, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = Color(0xFF202124))
                }
            }
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Quick Setup Script Command", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Run this on Mac Terminal:", fontSize = 12.sp, color = Color.Gray)
                    Text("curl -s https://gotlaptopparts.com/ai-setup/mac.sh | bash", fontSize = 13.sp, modifier = Modifier.background(Color(0xFFF1F3F4), RoundedCornerShape(4.dp)).padding(8.dp))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Run this on Windows PowerShell:", fontSize = 12.sp, color = Color.Gray)
                    Text("irm https://gotlaptopparts.com/ai-setup/windows.ps1 | iex", fontSize = 13.sp, modifier = Modifier.background(Color(0xFFF1F3F4), RoundedCornerShape(4.dp)).padding(8.dp))
                }
            }
        }
    }
}

@Composable
fun SavingsCalculatorTab() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Replace $82/month in AI Subscriptions", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Local AI runs entirely on your hardware for $0/month forever.", color = Color.Gray)
        }

        val services = listOf(
            Pair("ChatGPT Plus", "$20/month"),
            Pair("Perplexity Pro", "$20/month"),
            Pair("GitHub Copilot", "$10/month"),
            Pair("Claude Pro", "$20/month"),
            Pair("Grammarly Premium", "$12/month")
        }

        items(services.size) { index ->
            val service = services[index]
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(service.first, fontWeight = FontWeight.Bold)
                        Text("Replaced by local model", fontSize = 12.sp, color = Color.Gray)
                    }
                    Text(service.second, color = Color(0xFFD93025), fontWeight = FontWeight.Bold)
                }
            }
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F0FE)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Total Annual Savings", fontWeight = FontWeight.Bold, color = Color(0xFF1967D2))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("$984 / year", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF1967D2))
                }
            }
        }
    }
}

@Composable
fun StackOverviewTab() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("What Gets Installed", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Open source, private, no account required.", color = Color.Gray)
        }

        val tools = listOf(
            Pair("Ollama", "AI engine — runs all models locally ($0)"),
            Pair("LM Studio", "ChatGPT-style chat interface ($0)"),
            Pair("Jan.ai", "Fully offline, privacy-first chat ($0)"),
            Pair("AnythingLLM", "Chat with your documents locally ($0)"),
            Pair("Page Assist", "AI browser extension for Chrome & Firefox ($0)")
        }

        items(tools.size) { index ->
            val tool = tools[index]
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(tool.first, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(tool.second, fontSize = 14.sp)
                }
            }
        }
    }
}