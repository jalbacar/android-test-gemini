package com.jalbacar.testgemini.components

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.jalbacar.testgemini.R // Asegúrate de tener este import

@Composable
fun LoginButton(enabled: Boolean, onLoginClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onLoginClick,
        enabled = enabled,
        modifier = modifier
    ) {
        Text(stringResource(R.string.login_button_text)) // Cambio aquí
    }
}

@Composable
fun RememberPasswordButton(onRememberPasswordClick: () -> Unit, modifier: Modifier = Modifier) {
    TextButton(
        onClick = onRememberPasswordClick,
        modifier = modifier
    ) {
        Text(stringResource(R.string.remember_password_button_text)) // Cambio aquí
    }
}
