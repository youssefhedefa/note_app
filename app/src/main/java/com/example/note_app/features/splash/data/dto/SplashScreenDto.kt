package com.example.note_app.features.splash.data.dto

import androidx.compose.ui.graphics.painter.Painter

data class SplashScreenDto (
    val title: String,
    val  subtitle: String,
    val imagePath: Painter,
    val imageContentDescription: String,
)