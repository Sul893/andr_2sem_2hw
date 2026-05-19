package com.example.secondhomework.ui.navigation
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.secondhomework.ui.screens.DetailScreen
import com.example.secondhomework.ui.screens.MainScreenWithOnboarding
import com.example.secondhomework.ui.screens.MainViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "main") {
        composable("main") {
            val mainViewModel: MainViewModel = hiltViewModel()
            MainScreenWithOnboarding(
                viewModel = mainViewModel,
                onNavigateToDetail = { id -> navController.navigate("detail") }
            )
        }
        composable("detail") {
            DetailScreen()
        }
    }
}