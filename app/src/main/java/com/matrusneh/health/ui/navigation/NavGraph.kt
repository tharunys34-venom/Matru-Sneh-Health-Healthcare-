package com.matrusneh.health.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.matrusneh.health.MatruSnehApp
import com.matrusneh.health.ui.screens.onboarding.OnboardingScreen
import com.matrusneh.health.ui.screens.home.HomeScreen
import com.matrusneh.health.ui.screens.kickcounter.KickCounterScreen
import com.matrusneh.health.ui.screens.nutrition.NutritionScreen
import com.matrusneh.health.ui.screens.danger.DangerSignScreen
import com.matrusneh.health.ui.viewmodel.MainViewModel
import com.matrusneh.health.ui.viewmodel.MainViewModelFactory
import androidx.compose.ui.platform.LocalContext

import com.matrusneh.health.ui.screens.vitals.VitalsScreen
import com.matrusneh.health.ui.screens.reports.ReportScreen
import com.matrusneh.health.ui.screens.doctor.PatientDetailScreen
import com.matrusneh.health.ui.screens.doctor.StatisticsScreen

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Home : Screen("home")
    object KickCounter : Screen("kick_counter")
    object Nutrition : Screen("nutrition")
    object DangerSigns : Screen("danger_signs")
    object Reports : Screen("reports")
    object Vitals : Screen("vitals")
    object PatientDetail : Screen("patient_detail/{patientId}") {
        fun createRoute(patientId: String) = "patient_detail/$patientId"
    }
    object Statistics : Screen("statistics")
}

@Composable
fun NavGraph(navController: NavHostController, startDestination: String) {
    val context = LocalContext.current
    val repository = (context.applicationContext as MatruSnehApp).repository
    val mainViewModel: MainViewModel = viewModel(factory = MainViewModelFactory(repository))

    NavHost(navController = navController, startDestination = startDestination) {
        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                viewModel = mainViewModel,
                onFinished = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToKickCounter = { navController.navigate(Screen.KickCounter.route) },
                onNavigateToNutrition = { navController.navigate(Screen.Nutrition.route) },
                onNavigateToDangerSigns = { navController.navigate(Screen.DangerSigns.route) },
                onNavigateToReports = { navController.navigate(Screen.Reports.route) },
                onNavigateToVitals = { navController.navigate(Screen.Vitals.route) },
                onNavigateToPatientDetail = { patientId -> 
                    navController.navigate(Screen.PatientDetail.createRoute(patientId)) 
                },
                onNavigateToStatistics = { navController.navigate(Screen.Statistics.route) }
            )
        }
        composable(Screen.KickCounter.route) {
            KickCounterScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Nutrition.route) {
            NutritionScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DangerSigns.route) {
            DangerSignScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Reports.route) {
            ReportScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Vitals.route) {
            VitalsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.PatientDetail.route) { backStackEntry ->
            val patientId = backStackEntry.arguments?.getString("patientId") ?: ""
            PatientDetailScreen(patientId = patientId, onBack = { navController.popBackStack() })
        }
        composable(Screen.Statistics.route) {
            StatisticsScreen(onBack = { navController.popBackStack() })
        }
    }
}
