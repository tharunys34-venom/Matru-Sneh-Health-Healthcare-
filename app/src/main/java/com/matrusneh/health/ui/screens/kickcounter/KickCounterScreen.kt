package com.matrusneh.health.ui.screens.kickcounter

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.matrusneh.health.MatruSnehApp
import com.matrusneh.health.R
import com.matrusneh.health.data.local.KickEntry
import com.matrusneh.health.ui.viewmodel.KickCounterViewModel
import com.matrusneh.health.ui.viewmodel.KickCounterViewModelFactory
import androidx.compose.ui.platform.LocalContext
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KickCounterScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val repository = (context.applicationContext as MatruSnehApp).repository
    val viewModel: KickCounterViewModel = viewModel(factory = KickCounterViewModelFactory(repository))
    
    val kicks by viewModel.allKicks.collectAsState()
    
    var lastTapTime by remember { mutableStateOf(0L) }
    val debounceTime = 500L

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.kick_counter)) },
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
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val kicksToday = kicks.filter { isToday(it.timestamp) }.size
            
            Text("Total Kicks Today", style = MaterialTheme.typography.titleMedium)
            Text(
                text = kicksToday.toString(),
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = {
                    val currentTime = System.currentTimeMillis()
                    if (currentTime - lastTapTime > debounceTime) {
                        viewModel.addKick()
                        lastTapTime = currentTime
                    }
                },
                modifier = Modifier.size(200.dp),
                shape = androidx.compose.foundation.shape.CircleShape
            ) {
                Text("TAP KICK", fontSize = 24.sp)
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Text("Recent Kicks", style = MaterialTheme.typography.titleMedium, modifier = Modifier.align(Alignment.Start))
            
            LazyColumn(modifier = Modifier.fillMaxWidth()) {
                items(kicks.take(10)) { kick ->
                    KickItem(kick)
                }
            }
        }
    }
}

@Composable
fun KickItem(kick: KickEntry) {
    val sdf = SimpleDateFormat("hh:mm a, dd MMM", Locale.getDefault())
    val dateString = sdf.format(Date(kick.timestamp))
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Kick detected")
            Text(text = dateString, style = MaterialTheme.typography.bodySmall)
        }
    }
}

private fun isToday(timestamp: Long): Boolean {
    val now = Calendar.getInstance()
    val time = Calendar.getInstance()
    time.timeInMillis = timestamp
    return now.get(Calendar.YEAR) == time.get(Calendar.YEAR) &&
           now.get(Calendar.DAY_OF_YEAR) == time.get(Calendar.DAY_OF_YEAR)
}
