package com.matrusneh.health.ui.screens.nutrition

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.matrusneh.health.MatruSnehApp
import com.matrusneh.health.R
import com.matrusneh.health.data.local.NutritionEntry
import com.matrusneh.health.ui.viewmodel.NutritionViewModel
import com.matrusneh.health.ui.viewmodel.NutritionViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NutritionScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val repository = (context.applicationContext as MatruSnehApp).repository
    val viewModel: NutritionViewModel = viewModel(factory = NutritionViewModelFactory(repository))
    
    val entries by viewModel.todayNutrition.collectAsState()
    
    val foodItems = listOf("Ragi", "Greens", "Milk", "Pulses", "Fruits", "Water Intake")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.nutrition_tracker)) },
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
            Text("Daily Checklist", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))
            
            val completionPercentage = if (foodItems.isEmpty()) 0 else {
                val completedCount = entries.filter { it.completed }.size
                (completedCount.toFloat() / foodItems.size * 100).toInt()
            }
            
            LinearProgressIndicator(
                progress = completionPercentage / 100f,
                modifier = Modifier.fillMaxWidth().height(12.dp)
            )
            Text("Today's Progress: $completionPercentage%", style = MaterialTheme.typography.bodyMedium)
            
            Spacer(modifier = Modifier.height(24.dp))
            
            LazyColumn {
                items(foodItems) { food ->
                    val isChecked = entries.find { it.foodName == food }?.completed ?: false
                    NutritionItem(food, isChecked) {
                        viewModel.toggleNutrition(food, it)
                    }
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Health Tip", style = MaterialTheme.typography.titleSmall)
                    Text("Eat more greens to increase iron intake during pregnancy.", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable
fun NutritionItem(name: String, isChecked: Boolean, onToggle: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = isChecked, onCheckedChange = onToggle)
        Text(text = name, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(start = 8.dp))
    }
}
