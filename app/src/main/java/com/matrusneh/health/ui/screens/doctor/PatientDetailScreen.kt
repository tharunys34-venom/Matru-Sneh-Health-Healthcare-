package com.matrusneh.health.ui.screens.doctor

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.matrusneh.health.MatruSnehApp
import com.matrusneh.health.data.local.MedicalReport
import com.matrusneh.health.ui.viewmodel.HomeViewModel
import com.matrusneh.health.ui.viewmodel.HomeViewModelFactory
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PatientDetailScreen(patientId: String, onBack: () -> Unit) {
    val context = LocalContext.current
    val repository = (context.applicationContext as MatruSnehApp).repository
    val viewModel: HomeViewModel = viewModel(factory = HomeViewModelFactory(repository))
    
    val mothers by viewModel.registeredMothers.collectAsState()
    val mother = mothers.find { it.id == patientId }
    val reports by viewModel.allReports.collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(mother?.name ?: "Patient Details") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        mother?.let { m ->
            LazyColumn(
                modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Quick Summary", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Status: ${m.status}", color = if (m.status == "Critical") Color.Red else Color.Unspecified)
                            Text("Pregnancy Progress: Week ${m.week}")
                            Text("Last Check-in: ${SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(m.lastUpdate))}")
                        }
                    }
                }

                item {
                    Text("Medical Reports", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }

                items(reports) { report ->
                    ReportItem(report)
                }
            }
        } ?: Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
            Text("Patient not found")
        }
    }
}

@Composable
fun ReportItem(report: MedicalReport) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Icon(Icons.Default.Info, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(report.title, fontWeight = FontWeight.Bold)
                Text(report.category, style = MaterialTheme.typography.bodySmall)
                report.doctorNotes?.let {
                    Text("Note: $it", style = MaterialTheme.typography.bodyMedium, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)
                }
            }
        }
    }
}
