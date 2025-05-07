package com.housecall.meditrack.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.housecall.meditrack.navigation.AppNavGraph
import com.housecall.meditrack.ui.theme.MediTrackTheme
import com.housecall.meditrack.ui.screens.welcome.WelcomeScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val splashViewModel: MainActivityVM by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
        setContent {
            MediTrackTheme {
                val navController = rememberNavController()
                AppNavGraph(navController)
                WelcomeScreen(navController)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MediTrackTheme {
        WelcomeScreen(rememberNavController(), onCreateAccountClick = {}, onHaveAccountClick = {})
    }
}