package com.housecall.meditrack.ui.screens.welcome

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.housecall.meditrack.R
import com.housecall.meditrack.navigation.Screen
import com.housecall.meditrack.ui.theme.ColorBackground
import com.housecall.meditrack.ui.component.CustomButton


@Composable
fun WelcomeScreen(
    navController: NavController = rememberNavController(),
    onCreateAccountClick: () -> Unit = {},
    onHaveAccountClick: () -> Unit = {}
) {
    val mainViewModel = hiltViewModel<WelcomeVM>()
    // Provide a semantic container so TalkBack knows this is a standalone screen
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ColorBackground) // light blue background
            .semantics { contentDescription = "Welcome screen" }
    ) {
        // Centered logo
        Image(
            painter = painterResource(id = R.drawable.ic_logomark),
            contentDescription = "App logo",
            modifier = Modifier
                .align(Alignment.Center)
        )

        // Bottom actions
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 32.dp)
                .align(Alignment.BottomCenter),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Create New Account button
            CustomButton(
                text = "Create New Account",
                onClick = onCreateAccountClick //{ navController.navigate(Screen.CreateAccount.route) }
            )

            // "I already have an account" text link
            Text(
                text = "I already have an account",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = Color(0xFF007AFF),
                    fontWeight = FontWeight.Medium
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = { navController.navigate(Screen.Signin.route) }) // Navigate to SignIn screen
                    .semantics {
                        role = Role.Button
                        this.contentDescription = "I already have an account"
                    }
                    .padding(vertical = 8.dp)
            )
        }
    }
}


@Preview(showBackground = true, apiLevel = 34)
@Composable
fun WelcomeScreenPreview() {
    val dummyNavController = rememberNavController()
    WelcomeScreen(dummyNavController,
        onCreateAccountClick = { },
        onHaveAccountClick = { }
    )
}
