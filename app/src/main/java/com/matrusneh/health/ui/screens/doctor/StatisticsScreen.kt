package com.matrusneh.health.ui.screens.doctor

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.matrusneh.health.MatruSnehApp
import com.matrusneh.health.ui.viewmodel.HomeViewModel
import com.matrusneh.health.ui.viewmodel.HomeViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val repository = (context.applicationContext as MatruSnehApp).repository
    val viewModel: HomeViewModel = viewModel(factory = HomeViewModelFactory(repository))
    
    val mothers by viewModel.registeredMothers.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Practice Statistics") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                StatOverviewCard(mothers.size, mothers.count { it.status == "Critical" })
            }
            
            item {
                Text("Patient Distribution", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                DistributionRow("Normal", mothers.count { it.status == "Normal" }, Color(0xFF4CAF50))
                DistributionRow("Warning", mothers.count { it.status == "Warning" }, Color(0xFFFFA500))
                DistributionRow("Critical", mothers.count { it.status == "Critical" }, Color.Red)
            }
        }
    }
}

@Composable
fun StatOverviewCard(total: Int, critical: Int) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Overview", style = MaterialTheme.typography.titleSmall)
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("Total Patients", style = MaterialTheme.typography.labelSmall)
                    Text("$total", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                }
                Column {
                    Text("Critical Cases", style = MaterialTheme.typography.labelSmall)
                    Text("$critical", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = Color.Red)
                }
            }
        }
    }
}

@Composable
fun DistributionRow(label: String, count: Int, color: Color) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label)
        Text("$count", fontWeight = FontWeight.Bold, color = color)
    }
}
