package com.matrusneh.health.ui.screens.onboarding

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.matrusneh.health.R
import com.matrusneh.health.ui.viewmodel.MainViewModel
import java.util.*

@Composable
fun OnboardingScreen(viewModel: MainViewModel, onFinished: () -> Unit) {
    var step by remember { mutableIntStateOf(1) }
    var role by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var pregnancyDate by remember { mutableStateOf("") }
    var language by remember { mutableStateOf("English") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AnimatedContent(targetState = step, label = "OnboardingStep") { currentStep ->
            when (currentStep) {
                1 -> RoleSelectionStep(selectedRole = role, onRoleSelected = { 
                    role = it
                    step = 2
                })
                2 -> ProfileDetailsStep(
                    role = role,
                    name = name,
                    onNameChange = { name = it },
                    pregnancyDate = pregnancyDate,
                    onPregnancyDateChange = { pregnancyDate = it },
                    language = language,
                    onLanguageChange = { language = it },
                    onComplete = {
                        val calendar = Calendar.getInstance()
                        val timestamp = if (role == "PATIENT" && pregnancyDate.isNotBlank()) calendar.timeInMillis else null
                        val edd = if (timestamp != null) timestamp + (280L * 24 * 60 * 60 * 1000) else null
                        
                        viewModel.saveProfile(name, role, timestamp, edd, language)
                        onFinished()
                    }
                )
            }
        }
    }
}

@Composable
fun RoleSelectionStep(selectedRole: String, onRoleSelected: (String) -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Welcome to Matru-Sneh",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Please select your role to continue",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(40.dp))
        
        RoleCard(
            title = "I am a Mother",
            description = "Track your pregnancy, kicks, and health",
            icon = Icons.Default.Person,
            isSelected = selectedRole == "PATIENT",
            onClick = { onRoleSelected("PATIENT") }
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        RoleCard(
            title = "I am a Doctor",
            description = "Monitor your patients and review reports",
            icon = Icons.Default.Face,
            isSelected = selectedRole == "DOCTOR",
            onClick = { onRoleSelected("DOCTOR") }
        )
    }
}

@Composable
fun RoleCard(
    title: String,
    description: String,
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    OutlinedCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(
            width = if (isSelected) 2.dp else 1.dp,
            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
        ),
        colors = CardDefaults.outlinedCardColors(
            containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                tint = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(text = description, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
fun ProfileDetailsStep(
    role: String,
    name: String,
    onNameChange: (String) -> Unit,
    pregnancyDate: String,
    onPregnancyDateChange: (String) -> Unit,
    language: String,
    onLanguageChange: (String) -> Unit,
    onComplete: () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = if (role == "PATIENT") "Mother's Profile" else "Doctor's Profile",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(24.dp))
        
        OutlinedTextField(
            value = name,
            onValueChange = onNameChange,
            label = { Text(if (role == "PATIENT") "Your Name" else "Full Name / Clinic Name") },
            modifier = Modifier.fillMaxWidth()
        )
        
        if (role == "PATIENT") {
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = pregnancyDate,
                onValueChange = onPregnancyDateChange,
                label = { Text("Pregnancy Start Date (YYYY-MM-DD)") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Preferred Language", fontWeight = FontWeight.Medium)
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = language == "English", onClick = { onLanguageChange("English") })
            Text("English")
            Spacer(modifier = Modifier.width(24.dp))
            RadioButton(selected = language == "Kannada", onClick = { onLanguageChange("Kannada") })
            Text("Kannada")
        }

        Spacer(modifier = Modifier.height(32.dp))
        
        Button(
            onClick = onComplete,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            enabled = name.isNotBlank()
        ) {
            Text("Complete Setup")
        }
    }
}
