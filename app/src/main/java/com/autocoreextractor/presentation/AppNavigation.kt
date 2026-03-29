package com.autocoreextractor.presentation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.autocoreextractor.presentation.dashboard.DashboardScreen
import com.autocoreextractor.presentation.viewer.MarkdownViewerScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    
    NavHost(navController = navController, startDestination = "dashboard") {
        composable("dashboard") {
            DashboardScreen(
                onNavigateToViewer = { transcriptId ->
                    navController.navigate("viewer/$transcriptId")
                }
            )
        }
        composable(
            route = "viewer/{transcriptId}",
            arguments = listOf(navArgument("transcriptId") { type = NavType.LongType })
        ) {
            MarkdownViewerScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
