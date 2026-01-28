package org.marioonetti.firebasefundamentals.ui.screens.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import firebasefundamentals.composeapp.generated.resources.Res
import firebasefundamentals.composeapp.generated.resources.digimon_login
import firebasefundamentals.composeapp.generated.resources.login_button_text
import firebasefundamentals.composeapp.generated.resources.login_email_hint
import firebasefundamentals.composeapp.generated.resources.login_password_hint
import firebasefundamentals.composeapp.generated.resources.login_register_button_text
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.marioonetti.firebasefundamentals.ui.shared.ErrorComposable
import org.marioonetti.firebasefundamentals.ui.shared.NormalTextFieldComposable
import org.marioonetti.firebasefundamentals.ui.shared.OnboardingButton
import org.marioonetti.firebasefundamentals.ui.shared.PasswordTextFieldComposable
import org.marioonetti.firebasefundamentals.utils.MyAppColors
import org.marioonetti.firebasefundamentals.utils.Spacings

@Composable
fun LoginScreen(
    state: LoginState,
    onEvent: (LoginEvent) -> Unit
) {
    when (state) {
        is LoginState.Idle -> {
            LoginBodyComposable(
                state = state,
                onEvent = onEvent
            )
        }
        is LoginState.Error -> {
            ErrorComposable(
                error = state.error,
                onClick = { onEvent(LoginEvent.OnClose) }
            )
        }
    }
}

@Composable
private fun LoginBodyComposable(
    state: LoginState.Idle,
    onEvent: (LoginEvent) -> Unit
) {
    var passwordVisible by remember { mutableStateOf(false) }
    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(MyAppColors.DarkBlueBase, MyAppColors.LightBlue)
                )
            )
            .windowInsetsPadding(WindowInsets.ime),
        contentAlignment = Alignment.Center
    ) {
        BoxWithConstraints {
            if (maxWidth < 600.dp) {
                LoginPortrait(state, onEvent, passwordVisible, scrollState) { passwordVisible = !passwordVisible }
            } else {
                LoginLandscape(state, onEvent, passwordVisible, scrollState) { passwordVisible = !passwordVisible }
            }
        }
    }
}

@Composable
private fun LoginPortrait(
    state: LoginState.Idle,
    onEvent: (LoginEvent) -> Unit,
    passwordVisible: Boolean,
    scrollState: androidx.compose.foundation.ScrollState,
    onPasswordVisibilityChange: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(scrollState)
            .padding(Spacings.p32),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(resource = Res.drawable.digimon_login),
            contentDescription = "Digimon Login Logo",
            contentScale = ContentScale.FillWidth,
            modifier = Modifier.fillMaxWidth()
        )
        LoginForm(state, onEvent, passwordVisible, onPasswordVisibilityChange)
    }
}

@Composable
private fun LoginLandscape(
    state: LoginState.Idle,
    onEvent: (LoginEvent) -> Unit,
    passwordVisible: Boolean,
    scrollState: androidx.compose.foundation.ScrollState,
    onPasswordVisibilityChange: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxSize().padding(Spacings.p32),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(0.4f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(resource = Res.drawable.digimon_login),
                contentDescription = "Digimon Login Logo",
                contentScale = ContentScale.FillWidth,
                modifier = Modifier.fillMaxHeight()
            )
        }
        Column(
            modifier = Modifier
                .weight(0.6f)
                .verticalScroll(scrollState)
                .padding(start = Spacings.p32),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LoginForm(state, onEvent, passwordVisible, onPasswordVisibilityChange)
        }
    }
}

@Composable
private fun LoginForm(
    state: LoginState.Idle,
    onEvent: (LoginEvent) -> Unit,
    passwordVisible: Boolean,
    onPasswordVisibilityChange: () -> Unit
) {
    NormalTextFieldComposable(
        value = state.email,
        hint = stringResource(Res.string.login_email_hint),
        semanticText = "Campo para introducir el correo electrónico",
        onValueChange = { onEvent(LoginEvent.OnEmailChanged(it)) },
        isError = state.emailError != null,
        errorMessage = state.emailError
    )

    PasswordTextFieldComposable(
        value = state.password,
        hint = stringResource(Res.string.login_password_hint),
        passwordVisible = passwordVisible,
        semanticText = "Campo para introducir la contraseña",
        onValueChange = { onEvent(LoginEvent.OnPasswordChanged(it)) },
        onPasswordVisibilityChange = onPasswordVisibilityChange,
        isError = state.passwordError != null,
        errorMessage = state.passwordError
    )

    Spacer(modifier = Modifier.height(Spacings.p16))

    if (state.showLoading) {
        CircularProgressIndicator()
    } else {
        OnboardingButton(
            content = stringResource(Res.string.login_button_text),
            onClick = { onEvent(LoginEvent.OnLogIn) },
        )

        TextButton(
            onClick = { onEvent(LoginEvent.OnNavigateToRegister) },
            modifier = Modifier.padding(top = Spacings.p8).fillMaxWidth()
        ) {
            Text(
                text = stringResource(Res.string.login_register_button_text),
                fontFamily = FontFamily.Monospace,
                fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                color = MyAppColors.YellowButton
            )
        }
    }
}