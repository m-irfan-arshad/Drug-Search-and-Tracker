package com.housecall.meditrack.navigation

sealed class Screen(
    val route: String
){
    data object Welcome : Screen("welcome_screen")
    data object CreateAccount : Screen("create_account_screen")
    data object MedicationList : Screen("medication_list")
    data object Signin : Screen("sign_in")
}