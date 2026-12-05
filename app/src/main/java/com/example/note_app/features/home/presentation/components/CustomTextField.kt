package com.example.note_app.features.home.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color


@Composable
fun CustomTextField(
    controller: String,
    onValueChange: (String) -> Unit,
    label: String,
    singleLine: Boolean = true,
    error: String? = null
) {
    OutlinedTextField(
        value = controller,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        label = {
            Text(text = label)
        },
        singleLine = singleLine,
        isError = error != null,
        supportingText = {
            if (error != null) {
                Text(text = error)
            }
        },
        shape = MaterialTheme.shapes.medium,
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = Color.Black,
            unfocusedTextColor = Color.Black,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedBorderColor = Color.Black,
            unfocusedBorderColor = Color.LightGray,
            errorBorderColor = MaterialTheme.colorScheme.error,
            cursorColor = Color.Black
        )
    )
}
