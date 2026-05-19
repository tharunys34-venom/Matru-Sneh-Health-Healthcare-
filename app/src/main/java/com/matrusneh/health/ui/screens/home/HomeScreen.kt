package com.matrusneh.health.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.matrusneh.health.MatruSnehApp
import com.matrusneh.health.R
import com.matrusneh.health.data.local.RegisteredMother
import com.matrusneh.health.ui.viewmodel.HomeViewModel
import com.matrusneh.health.ui.viewmodel.HomeViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToKickCounter: () -> Unit,
    onNavigateToNutrition: () -> Unit,
    onNavigateToDangerSigns: () -> Unit,
    onNavigateToReports: () -> Unit,
    onNavigateToVitals: () -> Unit,
    onNavigateToPatientDetail: (String) -> Unit,
    onNavigateToStatistics: () -> Unit
) {
    val context = LocalContext.current
    val repository = (context.applicationContext as MatruSnehApp).repository
    val viewModel: HomeViewModel = viewModel(factory = HomeViewModelFactory(repository))
    
    val userProfile by viewModel.userProfile.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.app_name)) },
                actions = {
                    IconButton(onClick = { viewModel.switchRole() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Switch Role")
                    }
                    IconButton(onClick = { viewModel.logout() }) {
                        Icon(Icons.Default.AccountCircle, contentDescription = "Logout")
                    }
                }
            )
        }
    ) { padding ->
        userProfile?.let { profile ->
            if (profile.role == "DOCTOR") {
                DoctorDashboard(profile.name, viewModel, padding, onNavigateToPatientDetail, onNavigateToStatistics)
            } else {
                PatientDashboard(
                    name = profile.name,
                    pregnancyStartDate = profile.pregnancyStartDate,
                    viewModel = viewModel,
                    padding = padding,
                    onNavigateToKickCounter = onNavigateToKickCounter,
                    onNavigateToNutrition = onNavigateToNutrition,
                    onNavigateToDangerSigns = onNavigateToDangerSigns,
                    onNavigateToReports = onNavigateToReports,
                    onNavigateToVitals = onNavigateToVitals
                )
            }
        } ?: Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    }
}

@Composable
fun PatientDashboard(
    name: String,
    pregnancyStartDate: Long?,
    viewModel: HomeViewModel,
    padding: PaddingValues,
    onNavigateToKickCounter: () -> Unit,
    onNavigateToNutrition: () -> Unit,
    onNavigateToDangerSigns: () -> Unit,
    onNavigateToReports: () -> Unit,
    onNavigateToVitals: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .padding(padding)
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            val week = viewModel.calculatePregnancyWeek(pregnancyStartDate ?: 0L)
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Hello, $name!", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Week $week", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    Text(viewModel.getBabyGrowthUpdate(week), style = MaterialTheme.typography.bodyLarge)
                }
            }
        }

        item {
            Text("Quick Actions", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                DashboardCard(
                    title = "Kicks",
                    icon = Icons.Default.ThumbUp,
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    onClick = onNavigateToKickCounter,
                    modifier = Modifier.weight(1f)
                )
                DashboardCard(
                    title = "Nutrition",
                    icon = Icons.Default.ShoppingCart,
                    color = MaterialTheme.colorScheme.tertiaryContainer,
                    onClick = onNavigateToNutrition,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                DashboardCard(
                    title = "Reports",
                    icon = Icons.Default.Info,
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    onClick = onNavigateToReports,
                    modifier = Modifier.weight(1f)
                )
                DashboardCard(
                    title = "Vitals",
                    icon = Icons.Default.Favorite,
                    color = MaterialTheme.colorScheme.errorContainer,
                    onClick = onNavigateToVitals,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        item {
            Button(
                onClick = onNavigateToDangerSigns,
                modifier = Modifier.fillMaxWidth().height(64.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                shape = MaterialTheme.shapes.medium
            ) {
                Icon(Icons.Default.Warning, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("EMERGENCY DANGER SIGNS", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun DoctorDashboard(
    name: String, 
    viewModel: HomeViewModel, 
    padding: PaddingValues,
    onNavigateToPatientDetail: (String) -> Unit,
    onNavigateToStatistics: () -> Unit
) {
    val mothers by viewModel.registeredMothers.collectAsState()
    
    LazyColumn(
        modifier = Modifier
            .padding(padding)
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Doctor's Portal", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("Welcome back, Dr. $name", style = MaterialTheme.typography.bodyMedium)
        }

        item {
            Text("Registered Mothers (${mothers.size})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }

        items(mothers) { mother ->
            MotherItem(mother, onClick = { onNavigateToPatientDetail(mother.id) })
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedButton(
                onClick = onNavigateToStatistics,
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium
            ) {
                Icon(Icons.Default.Menu, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("View Detailed Statistics")
            }
        }
    }
}

@Composable
fun MotherItem(mother: RegisteredMother, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(mother.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("Week ${mother.week}", style = MaterialTheme.typography.bodySmall)
            }
            
            val statusColor = when (mother.status) {
                "Critical" -> Color.Red
                "Warning" -> Color(0xFFFFA500)
                else -> Color(0xFF4CAF50)
            }
            
            Surface(
                color = statusColor.copy(alpha = 0.1f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = mother.status,
                    color = statusColor,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            
            IconButton(onClick = { /* TODO: View Reports */ }) {
                Icon(Icons.Default.KeyboardArrowRight, contentDescription = "Details")
            }
        }
    }
}

@Composable
fun DashboardCard(title: String, icon: ImageVector, color: Color, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        onClick = onClick,
        modifier = modifier.height(100.dp),
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(12.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.height(4.dp))
            Text(title, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
        }
    }
}
