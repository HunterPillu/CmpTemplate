package com.cmp.template

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import com.cmp.template.ui.home.HomeScreen
import com.cmp.template.ui.login.LoginScreen
import com.cmp.template.ui.splash.SplashScreen
import org.jetbrains.compose.ui.tooling.preview.Preview

enum class Screen {
    Splash, Login, Home
}

@Composable
@Preview
fun App() {
    MaterialTheme {
        var currentScreen by remember { mutableStateOf(Screen.Splash) }

        when (currentScreen) {
            Screen.Splash -> SplashScreen {
                currentScreen = Screen.Login
            }
            Screen.Login -> LoginScreen(
                onLoginSuccess = {
                    currentScreen = Screen.Home
                }
            )
            Screen.Home -> {
                HomeScreen()
            }
        }
    }
}
