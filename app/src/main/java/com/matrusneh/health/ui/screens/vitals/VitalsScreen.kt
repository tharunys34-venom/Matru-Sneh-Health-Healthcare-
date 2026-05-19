package com.matrusneh.health.ui.screens.vitals

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.matrusneh.health.MatruSnehApp
import com.matrusneh.health.data.local.VitalsEntry
import com.matrusneh.health.ui.viewmodel.HomeViewModel
import com.matrusneh.health.ui.viewmodel.HomeViewModelFactory
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VitalsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val repository = (context.applicationContext as MatruSnehApp).repository
    val viewModel: HomeViewModel = viewModel(factory = HomeViewModelFactory(repository))
    val vitalsList by viewModel.allVitals.collectAsState(initial = emptyList())
    
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Health Vitals") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) { padding ->
        if (vitalsList.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text("No vitals logged yet. Tap + to add.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.padding(padding).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(vitalsList) { entry ->
                    VitalsCard(entry)
                }
            }
        }
    }

    if (showAddDialog) {
        AddVitalsDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { weight, sys, dia ->
                viewModel.logVitals(weight, sys, dia)
                showAddDialog = false
            }
        )
    }
}

@Composable
fun VitalsCard(entry: VitalsEntry) {
    val dateStr = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(Date(entry.timestamp))
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(dateStr, style = MaterialTheme.typography.labelMedium)
                if (entry.sysBp != null && entry.sysBp!! > 140) {
                    Text("High BP Alert", color = Color.Red, style = MaterialTheme.typography.labelMedium)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                VitalsStat(label = "Weight", value = "${entry.weight} kg", modifier = Modifier.weight(1f))
                VitalsStat(label = "BP", value = "${entry.sysBp}/${entry.diaBp}", modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun VitalsStat(label: String, value: String, modifier: Modifier) {
    Column(modifier = modifier) {
        Text(label, style = MaterialTheme.typography.labelSmall)
        Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun AddVitalsDialog(onDismiss: () -> Unit, onConfirm: (Float, Int, Int) -> Unit) {
    var weight by remember { mutableStateOf("") }
    var sys by remember { mutableStateOf("") }
    var dia by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Vitals") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = weight, onValueChange = { weight = it }, label = { Text("Weight (kg)") })
                OutlinedTextField(value = sys, onValueChange = { sys = it }, label = { Text("Systolic BP (e.g. 120)") })
                OutlinedTextField(value = dia, onValueChange = { dia = it }, label = { Text("Diastolic BP (e.g. 80)") })
            }
        },
        confirmButton = {
            Button(onClick = { 
                val w = weight.toFloatOrNull() ?: 0f
                val s = sys.toIntOrNull() ?: 0
                val d = dia.toIntOrNull() ?: 0
                onConfirm(w, s, d)
            }) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}
