package com.matrusneh.health.ui.screens.danger

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.matrusneh.health.MatruSnehApp
import com.matrusneh.health.R
import com.matrusneh.health.ui.viewmodel.DangerViewModel
import com.matrusneh.health.ui.viewmodel.DangerViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DangerSignScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val repository = (context.applicationContext as MatruSnehApp).repository
    val viewModel: DangerViewModel = viewModel(factory = DangerViewModelFactory(repository))
    
    var showWarning by remember { mutableStateOf(false) }
    val symptoms = listOf("High swelling", "Bleeding", "Severe headache", "Fever", "Reduced baby movement")
    val selectedSymptoms = remember { mutableStateListOf<String>() }

    if (showWarning) {
        WarningOverlay { showWarning = false }
    } else {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(stringResource(R.string.danger_signs)) },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                    }
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text("Select any symptoms you are experiencing:", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(16.dp))
                
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(symptoms) { symptom ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(vertical = 8.dp)
                        ) {
                            Checkbox(
                                checked = selectedSymptoms.contains(symptom),
                                onCheckedChange = {
                                    if (it) selectedSymptoms.add(symptom) else selectedSymptoms.remove(symptom)
                                }
                            )
                            Text(symptom, style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
                
                Button(
                    onClick = {
                        if (selectedSymptoms.isNotEmpty()) {
                            selectedSymptoms.forEach { viewModel.reportDangerSign(it, "High") }
                            showWarning = true
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                ) {
                    Text("CHECK STATUS", color = Color.White)
                }
            }
        }
    }
}

@Composable
fun WarningOverlay(onDismiss: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Red.copy(alpha = 0.9f))
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.Warning, contentDescription = null, tint = Color.White, modifier = Modifier.size(100.dp))
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                "DANGER SIGN DETECTED",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                "Please visit the nearest hospital immediately or contact your doctor.",
                color = Color.White,
                style = MaterialTheme.typography.bodyLarge,
                lineHeight = 24.sp
            )
            Spacer(modifier = Modifier.height(48.dp))
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = Color.White)
            ) {
                Text("I UNDERSTAND", color = Color.Red)
            }
        }
    }
}
