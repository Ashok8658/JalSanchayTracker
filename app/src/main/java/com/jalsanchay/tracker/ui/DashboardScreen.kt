package com.jalsanchay.tracker.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import android.content.Intent
import com.jalsanchay.tracker.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(viewModel: MainViewModel) {
    val totalWaterCollected by viewModel.totalWaterCollected.collectAsState()
    val waterCollectedToday by viewModel.waterCollectedToday.collectAsState()
    val tankCapacity by viewModel.tankCapacity.collectAsState()
    val context = LocalContext.current
    
    var rainfallInput by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Jal-Sanchay Tracker") },
                actions = {
                    IconButton(onClick = {
                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            val waterDays = if (totalWaterCollected > 0) totalWaterCollected / 540 else 0.0
                            putExtra(Intent.EXTRA_TEXT, "I've saved ${String.format("%.1f", totalWaterCollected)} Liters of water (equivalent to ${String.format("%.1f", waterDays)} Household Water Days) using the Jal-Sanchay Tracker! 🌱💧")
                        }
                        context.startActivity(Intent.createChooser(shareIntent, "Share your achievement"))
                    }) {
                        Icon(Icons.Filled.Share, contentDescription = "Share Achievement")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        
        // Use demo values if real values are 0 for demonstration purposes
        val displayTankCapacity = if (tankCapacity > 0) tankCapacity else 5000.0
        val displayTotalWater = if (totalWaterCollected > 0) totalWaterCollected else 1250.0
        val displayTodayWater = if (waterCollectedToday > 0) waterCollectedToday else 150.0

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Stats Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                StatCard(
                    title = "Saved Today",
                    value = "${String.format("%.1f", displayTodayWater)} L",
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    title = "Total Saved",
                    value = "${String.format("%.1f", displayTotalWater)} L",
                    modifier = Modifier.weight(1f)
                )
            }
            
            // Household Water Days (Assume 135L per person per day, household of 4 = 540L/day)
            val waterDays = displayTotalWater / 540
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Impact Score", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSecondaryContainer)
                    Text("Equivalent to ${String.format("%.1f", waterDays)} Household Water Days", 
                         style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                }
            }

            // Water Tank Visualization
            val fillPercentage = (displayTotalWater / displayTankCapacity).coerceIn(0.0, 1.0)
            WaterTank(fillPercentage = fillPercentage.toFloat(), capacity = displayTankCapacity, current = displayTotalWater)

            // Input Section
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Log Rainfall", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = rainfallInput,
                            onValueChange = { rainfallInput = it },
                            label = { Text("Rainfall (mm)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f)
                        )
                        Button(
                            onClick = {
                                val rain = rainfallInput.toDoubleOrNull()
                                if (rain != null && rain > 0) {
                                    viewModel.addRainfall(rain)
                                    rainfallInput = ""
                                }
                            }
                        ) {
                            Text("Add")
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    TextButton(
                        onClick = { viewModel.fetchRainfallFromApi() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Auto-Fetch Today's Rainfall via API")
                    }
                }
            }

            // Tips Section
            TipsSection(fillPercentage = fillPercentage.toFloat())
        }
    }
}

@Composable
fun StatCard(title: String, value: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(title, style = MaterialTheme.typography.bodyMedium)
            Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun WaterTank(fillPercentage: Float, capacity: Double, current: Double) {
    val animatedFill by animateFloatAsState(
        targetValue = fillPercentage,
        animationSpec = tween(durationMillis = 1000),
        label = "tankFill"
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Tank Status", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        
        Box(
            modifier = Modifier
                .height(200.dp)
                .width(150.dp)
                .clip(RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(animatedFill)
                    .background(MaterialTheme.colorScheme.primary)
                    .align(Alignment.BottomCenter)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text("${String.format("%.0f", current)}L / ${String.format("%.0f", capacity)}L (${(fillPercentage * 100).toInt()}%)")
    }
}
