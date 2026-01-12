/**
 * Projeto desenvolvido por ArrowLab - Luis Roberto
 * GitHub: PsyDucks2
 */
package com.example.oryn.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.oryn.presentation.add_transaction.AddTransactionScreen
import com.example.oryn.presentation.add_income.AddIncomeScreen
import com.example.oryn.presentation.add_expense.AddExpenseScreen
import com.example.oryn.presentation.home.HomeScreen
import com.example.oryn.presentation.reports.ReportsScreen
import com.example.oryn.presentation.statistics.StatisticsScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onAddTransactionClick = {
                    navController.navigate(Screen.AddTransaction.route)
                },
                onAddIncomeClick = {
                    navController.navigate(Screen.AddIncome.route)
                },
                onAddExpenseClick = {
                    navController.navigate(Screen.AddExpense.route)
                },
                onReportsClick = {
                    navController.navigate(Screen.Reports.route)
                },
                onStatisticsClick = {
                    navController.navigate(Screen.Statistics.route)
                }
            )
        }
        
        composable(Screen.AddTransaction.route) {
            AddTransactionScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onTransactionSaved = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.AddIncome.route) {
            AddIncomeScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onIncomeSaved = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.AddExpense.route) {
            AddExpenseScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onExpenseSaved = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.Reports.route) {
            ReportsScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.Statistics.route) {
            StatisticsScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
