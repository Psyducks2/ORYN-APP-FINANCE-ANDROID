/**
 * Projeto desenvolvido por ArrowLab - Luis Roberto
 * GitHub: PsyDucks2
 */
package com.example.oryn.presentation.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object AddTransaction : Screen("add_transaction")
    object AddIncome : Screen("add_income")
    object AddExpense : Screen("add_expense")
    object Reports : Screen("reports")
    object Statistics : Screen("statistics")
}
