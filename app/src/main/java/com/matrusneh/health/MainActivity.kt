package com.matrusneh.health

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.matrusneh.health.ui.navigation.NavGraph
import com.matrusneh.health.ui.navigation.Screen
import com.matrusneh.health.ui.theme.MatruSnehHealthTheme
import com.matrusneh.health.ui.viewmodel.MainViewModel
import com.matrusneh.health.ui.viewmodel.MainViewModelFactory

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels {
        MainViewModelFactory((application as MatruSnehApp).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MatruSnehHealthTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val userProfile by viewModel.userProfile.collectAsState()
                    val navController = rememberNavController()
                    
                    if (userProfile != null) {
                        NavGraph(navController = navController, startDestination = Screen.Home.route)
                    } else {
                        NavGraph(navController = navController, startDestination = Screen.Onboarding.route)
                    }
                }
            }
        }
    }
}
