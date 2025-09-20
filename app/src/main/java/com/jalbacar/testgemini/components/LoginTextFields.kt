package com.jalbacar.testgemini.components

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import com.jalbacar.testgemini.R // Asegúrate de tener este import

@Composable
fun UserTextField(username: String, onUsernameChange: (String) -> Unit, modifier: Modifier = Modifier) {
    OutlinedTextField(
        value = username,
        onValueChange = onUsernameChange,
        label = { Text(stringResource(R.string.username_label)) }, // Cambio aquí
        modifier = modifier
    )
}

@Composable
fun PasswordTextField(password: String, onPasswordChange: (String) -> Unit, modifier: Modifier = Modifier) {
    OutlinedTextField(
        value = password,
        onValueChange = onPasswordChange,
        label = { Text(stringResource(R.string.password_label)) }, // Cambio aquí
        visualTransformation = PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        modifier = modifier
    )
}
