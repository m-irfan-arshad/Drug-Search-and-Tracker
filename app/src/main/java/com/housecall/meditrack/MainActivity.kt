package com.housecall.meditrack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.housecall.meditrack.ui.theme.MediTrackTheme
import com.housecall.meditrack.ui.screens.welcome.WelcomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MediTrackTheme {
                WelcomeScreen(onCreateAccountClick = {}, onHaveAccountClick = {})
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MediTrackTheme {
        WelcomeScreen(onCreateAccountClick = {}, onHaveAccountClick = {})
    }
}