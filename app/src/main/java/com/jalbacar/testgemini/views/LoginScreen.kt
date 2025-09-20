package com.jalbacar.testgemini.views

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jalbacar.testgemini.components.LoginButton
import com.jalbacar.testgemini.components.PasswordTextField
import com.jalbacar.testgemini.components.RememberPasswordButton
import com.jalbacar.testgemini.components.UserTextField
import com.jalbacar.testgemini.viewmodel.LoginViewModel

@Composable
fun LoginScreen(loginViewModel: LoginViewModel = viewModel()) {
    val username by loginViewModel.username.collectAsStateWithLifecycle()
    val password by loginViewModel.password.collectAsStateWithLifecycle()
    val loginEnabled by loginViewModel.isLoginEnabled.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        UserTextField(
            username = username, // CORREGIDO: Usar la variable local
            onUsernameChange = { loginViewModel.onUsernameChanged(it) }
        )
        Spacer(modifier = Modifier.height(8.dp))
        PasswordTextField(
            password = password, // CORREGIDO: Usar la variable local
            onPasswordChange = { loginViewModel.onPasswordChanged(it) }
        )
        Spacer(modifier = Modifier.height(16.dp))
        LoginButton(
            enabled = loginEnabled, // CORREGIDO: Usar la variable local
            onLoginClick = { loginViewModel.onLoginClicked() }
        )
        Spacer(modifier = Modifier.height(8.dp))
        RememberPasswordButton(
            onRememberPasswordClick = { loginViewModel.onRememberPasswordClicked() }
        )
    }
}
