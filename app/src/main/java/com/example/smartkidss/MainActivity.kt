package com.example.smartkidss

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.smartkidss.ui.theme.SmartKidssTheme
import com.example.smartkidss.view.screen.auth.LoginScreen
import com.example.smartkidss.view.screen.auth.RegisterScreen
import com.example.smartkidss.view.screen.home.HomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartKidssTheme {
                val navController = rememberNavController()
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Cyan),
                    color = Color.Cyan
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = "register"
                    ) {
                        composable("register") {
                            RegisterScreen(navController)
                        }
                        composable("login") {
                            LoginScreen(navController)
                        }
                        composable("home") {
                            HomeScreen(navController)
                        }
                    }
                }
            }
        }
    }
}
