package com.housecall.meditrack.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.housecall.meditrack.ui.screens.signin.SigninScreen
import com.housecall.meditrack.ui.screens.signup.CreateAccountScreen
import com.housecall.meditrack.ui.screens.welcome.WelcomeScreen
import com.housecall.meditrack.ui.screens.medication.MedicationList

@Composable
fun AppNavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Welcome.route
    ) {
        composable(route = Screen.Welcome.route) {
            WelcomeScreen(navController = navController, onCreateAccountClick = {
                navController.navigate(Screen.CreateAccount.route)
            }, onHaveAccountClick = {
                navController.navigate(Screen.Signin.route)
            })
        }
        composable(route = Screen.CreateAccount.route) {
            CreateAccountScreen(navController = navController)
        }
        composable(route = Screen.Signin.route) {
            SigninScreen(navController = navController)
        }
        composable(route = Screen.MedicationList.route) {
            MedicationList()
        }
    }
}