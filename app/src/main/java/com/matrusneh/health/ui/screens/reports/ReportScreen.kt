package com.matrusneh.health.ui.screens.reports

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.matrusneh.health.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.reports)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                Text("Weekly Kick Trends", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                SimpleBarChart(data = listOf(10, 12, 8, 15, 11, 14, 13))
            }
            
            item {
                Text("Nutrition Completion Rate", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = 0.85f,
                    modifier = Modifier.fillMaxWidth().height(16.dp),
                    strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                )
                Text("85% this week", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
fun SimpleBarChart(data: List<Int>) {
    val max = data.maxOrNull() ?: 1
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.Bottom
    ) {
        data.forEach { value ->
            val heightPercent = value.toFloat() / max
            Box(
                modifier = Modifier
                    .width(20.dp)
                    .fillMaxHeight(heightPercent)
                    .background(MaterialTheme.colorScheme.primary, shape = MaterialTheme.shapes.extraSmall)
            )
        }
    }
}
