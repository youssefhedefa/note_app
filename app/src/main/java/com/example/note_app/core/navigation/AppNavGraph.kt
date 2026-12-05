package com.example.note_app.core.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.note_app.features.home.data.dataSource.localDataSource.NotesDB
import com.example.note_app.features.home.data.repo.NotesRepo
import com.example.note_app.features.home.presentation.screens.HomeScreen
import com.example.note_app.features.home.presentation.viewModel.NoteViewModel
import com.example.note_app.features.home.presentation.viewModel.NoteViewModelFactory
import com.example.note_app.features.splash.presentation.screens.SplashScreen
import kotlin.jvm.java

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController, startDestination = Routes.SPLASH) {
        composable(Routes.SPLASH) { SplashScreen(Modifier.fillMaxSize(), navController) }
        composable(Routes.HOME) {
            val dataBase = NotesDB.getInstance(navController.context)
            val repo = NotesRepo(dataBase.noteDao)
            val viewModelFactory = NoteViewModelFactory(repo)
            val noteViewModel = ViewModelProvider(
                navController.currentBackStackEntry!!,
                viewModelFactory
            )[NoteViewModel::class.java]
            HomeScreen(Modifier.fillMaxSize(),navController = navController, noteViewModel)
        }
    }
}