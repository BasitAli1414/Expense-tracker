package com.daily.wallet.money.tracker.expensetracker.screen

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavHostScreen() {

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "/splash") {
        composable(route = "/splash") {
            SplashScreen {
                navController.navigate("/home") {
                    popUpTo("/splash") { inclusive = true }
                }
            }
        }

        composable(route = "/home") {
            HomeScreen(navController)
        }
        composable(route = "/add") {
            AddExpenseScreen(navController)
        }
        composable(route = "/transaction_detail") {
            TransactionsDetailScreen(navController)
        }
        composable(route = "/notification") {
            NotificationScreen(navController)
        }
    }
}