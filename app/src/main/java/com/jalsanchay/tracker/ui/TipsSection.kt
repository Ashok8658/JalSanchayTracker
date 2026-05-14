package com.jalsanchay.tracker.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun TipsSection(fillPercentage: Float) {
    val tip = when {
        fillPercentage == 0f -> "Tip: Start logging your rainfall! Even light showers can harvest significant water from a large roof."
        fillPercentage < 0.2f -> "Tip: Check your gutters for debris to ensure maximum flow into your tank."
        fillPercentage < 0.8f -> "Great job! You're saving water. Consider using this harvested water for your garden or car washing."
        else -> "Your tank is almost full! Use the saved water to reduce reliance on municipal supply, but watch out for overflow."
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                "💡 Smart Tip", 
                style = MaterialTheme.typography.titleMedium, 
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onTertiaryContainer
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                tip, 
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onTertiaryContainer
            )
        }
    }
}
