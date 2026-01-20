package com.example.second_hm_android.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.second_hm_android.screens.HomeScreen
import com.example.second_hm_android.screens.InputScreen
import com.example.second_hm_android.screens.ResultScreen
import com.example.second_hm_android.viewmodel.SplitViewModel

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Input : Screen("input")
    object Result : Screen("result/{calcId}") {
        fun createRoute(calcId: String) = "result/$calcId"
    }
}

@Composable
fun SplitMateNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    viewModel: SplitViewModel = viewModel()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onStartClick = {
                    navController.navigate(Screen.Input.route)
                }
            )
        }
        
        composable(Screen.Input.route) {
            InputScreen(
                viewModel = viewModel,
                onCalculateClick = { calcId ->
                    navController.navigate(Screen.Result.createRoute(calcId))
                }
            )
        }
        
        composable(
            route = Screen.Result.route,
            arguments = listOf(
                navArgument("calcId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val calcId = backStackEntry.arguments?.getString("calcId") ?: ""
            ResultScreen(
                calcId = calcId,
                viewModel = viewModel,
                onBackToEdit = {
                    navController.popBackStack()
                },
                onNewCalculation = {
                    viewModel.resetInput()
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
