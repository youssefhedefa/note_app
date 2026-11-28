package com.example.note_app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle

private val Default = Typography()

private fun TextStyle.withMagra() = copy(fontFamily = AppFontFamily)

val Typography = Typography(
    displayLarge = Default.displayLarge.withMagra(),
    displayMedium = Default.displayMedium.withMagra(),
    displaySmall = Default.displaySmall.withMagra(),
    headlineLarge = Default.headlineLarge.withMagra(),
    headlineMedium = Default.headlineMedium.withMagra(),
    headlineSmall = Default.headlineSmall.withMagra(),
    titleLarge = Default.titleLarge.withMagra(),
    titleMedium = Default.titleMedium.withMagra(),
    titleSmall = Default.titleSmall.withMagra(),
    bodyLarge = Default.bodyLarge.withMagra(),
    bodyMedium = Default.bodyMedium.withMagra(),
    bodySmall = Default.bodySmall.withMagra(),
    labelLarge = Default.labelLarge.withMagra(),
    labelMedium = Default.labelMedium.withMagra(),
    labelSmall = Default.labelSmall.withMagra(),
)
