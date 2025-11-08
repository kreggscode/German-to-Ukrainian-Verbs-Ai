package com.kreggscode.german_ukrainianverbs

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.core.view.WindowCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.kreggscode.german_ukrainianverbs.navigation.Screen
import com.kreggscode.german_ukrainianverbs.ui.screens.*
import com.kreggscode.german_ukrainianverbs.ui.theme.GermanUkrainianVerbsAITheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        WindowCompat.setDecorFitsSystemWindows(window, false)
        
        setContent {
            var isDarkTheme by remember { mutableStateOf(false) }
            
            GermanUkrainianVerbsAITheme(darkTheme = isDarkTheme) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Home.route
                    ) {
                        composable(Screen.Home.route) {
                            HomeScreen(
                                navController = navController,
                                isDarkTheme = isDarkTheme,
                                onThemeToggle = { isDarkTheme = !isDarkTheme }
                            )
                        }
                        composable(Screen.GermanVerbs.route) {
                            GermanVerbsScreen(navController = navController)
                        }
                        composable(Screen.GermanVerbDetail.route) { backStackEntry ->
                            val verbId = backStackEntry.arguments?.getString("verbId")?.toIntOrNull()
                            if (verbId != null) {
                                GermanVerbDetailScreen(
                                    verbId = verbId,
                                    navController = navController
                                )
                            }
                        }
                        composable(Screen.UkrainianVerbs.route) {
                            UkrainianVerbsScreen(navController = navController)
                        }
                        composable(Screen.UkrainianVerbDetail.route) { backStackEntry ->
                            val verbId = backStackEntry.arguments?.getString("verbId")?.toIntOrNull()
                            if (verbId != null) {
                                UkrainianVerbDetailScreen(
                                    verbId = verbId,
                                    navController = navController
                                )
                            }
                        }
                        composable(Screen.Scanner.route) {
                            ScannerScreen(navController = navController)
                        }
                        composable(Screen.Chat.route) {
                            ChatScreen(navController = navController)
                        }
                    }
                }
            }
        }
    }
}
