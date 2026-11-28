package com.example.note_app.features.home.presentation.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AppBarRow
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.note_app.R
import com.example.note_app.features.home.presentation.components.CalenderButton
import com.example.note_app.features.home.presentation.components.DatePickerComponent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(modifier: Modifier = Modifier,navController: NavController){
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(title = {
                Text(text = "Home")
            },
                actions = {
                    CalenderButton()
                }
                )
        }
    ) {
        innerPadding ->
        HomeScreenContent(
            modifier = modifier.padding(innerPadding)
        )
    }
}

@Composable
fun HomeScreenContent(modifier: Modifier) {
    Column(
        modifier = modifier
    ) {
        DatePickerComponent()
    }
}