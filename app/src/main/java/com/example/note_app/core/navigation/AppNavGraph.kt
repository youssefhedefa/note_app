package com.example.note_app.core.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.note_app.features.home.presentation.screens.HomeScreen
import com.example.note_app.features.splash.presentation.screens.SplashScreen

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController, startDestination = Routes.HOME) {
        composable(Routes.SPLASH) { SplashScreen(Modifier.fillMaxSize(), navController) }
        composable(Routes.HOME) { HomeScreen(Modifier.fillMaxSize(),navController = navController) }
    }
}