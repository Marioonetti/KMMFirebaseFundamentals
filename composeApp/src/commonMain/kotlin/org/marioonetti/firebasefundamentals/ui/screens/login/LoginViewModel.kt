package org.marioonetti.firebasefundamentals.ui.screens.login

import kotlinx.coroutines.launch
import org.marioonetti.firebasefundamentals.domain.core.AppError
import org.marioonetti.firebasefundamentals.domain.repository.UserRepository
import org.marioonetti.firebasefundamentals.ui.RootViewModel
import org.marioonetti.firebasefundamentals.ui.ViewEffect
import org.marioonetti.firebasefundamentals.ui.ViewEvent
import org.marioonetti.firebasefundamentals.ui.ViewState

class LoginViewModel(

    private val userRepository: UserRepository,

) : RootViewModel<LoginState, LoginEvent, LoginEffect>(LoginState.Idle()) {



    override fun onEvent(event: LoginEvent) {

        when (event) {

            is LoginEvent.OnEmailChanged -> {

                if (uiState.value is LoginState.Idle) {

                    updateState { (this as LoginState.Idle).copy(email = event.newEmail, emailError = null) }

                }

            }

            is LoginEvent.OnPasswordChanged -> {

                if (uiState.value is LoginState.Idle) {

                    updateState {

                        (this as? LoginState.Idle)?.copy(password = event.newPassword, passwordError = null) ?: this

                    }

                }

            }

            is LoginEvent.OnCheckFields -> {

                if (uiState.value is LoginState.Idle) {



                }

            }

            is LoginEvent.OnNavigateToRegister -> {

                vmScope.launch {

                    setEffect(LoginEffect.OnNavigateToRegister)

                }

            }

            is LoginEvent.OnLogIn -> {

                val currentState = uiState.value

                if (currentState is LoginState.Idle) {

                    var newEmailError: String? = null

                    var newPasswordError: String? = null



                    if (currentState.email.isBlank()) {

                        newEmailError = "El email no puede estar vacío"

                    } else if (!isValidEmail(currentState.email)) {

                        newEmailError = "Formato de email incorrecto"

                    }



                    if (currentState.password.isBlank()) {

                        newPasswordError = "La contraseña no puede estar vacía"

                    } else if (!isPasswordValid(currentState.password)) {

                        newPasswordError = "La contraseña debe tener al menos 6 caracteres"

                    }



                    if (newEmailError != null || newPasswordError != null) {

                        updateState {

                            currentState.copy(

                                emailError = newEmailError,

                                passwordError = newPasswordError

                            )

                        }

                        return

                    }



                    updateState { currentState.copy(showLoading = true, emailError = null, passwordError = null) }

                    vmScope.launch {

                        userRepository.logIn(

                            currentState.email.trim(),

                            currentState.password.trim()

                        ).fold(

                            error = {

                                updateState { currentState.copy(passwordError = "Email o contraseña incorrectos", emailError = null, showLoading = false) }

                            },

                            success = {

                                vmScope.launch {

                                    setEffect(LoginEffect.OnNavigateToHome)

                                }

                            }

                        )

                    }

                }

            }

            is LoginEvent.OnClose -> updateState { LoginState.Idle() }

        }

    }



        private fun isValidEmail(email: String): Boolean {



            return email.matches(Regex("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}"))



        }



    private fun isPasswordValid(password: String): Boolean {

        return password.length >= 6

    }

}

sealed class LoginState: ViewState() {
    data class Idle(
        val email: String = "",
        val password: String = "",
        val showLoading: Boolean = false,
        val emailError: String? = null,
        val passwordError: String? = null
    ): LoginState()

    data class Error(
        val error: AppError
    ): LoginState()
}

sealed class LoginEvent : ViewEvent() {
    data class OnEmailChanged(val newEmail: String) : LoginEvent()
    data class OnPasswordChanged(val newPassword: String) : LoginEvent()
    data object OnCheckFields : LoginEvent()

    data object OnLogIn : LoginEvent()
    data object OnNavigateToRegister : LoginEvent()
    data object OnClose : LoginEvent()
}

sealed class LoginEffect : ViewEffect() {
    data object OnNavigateToHome : LoginEffect()
    data object OnNavigateToRegister : LoginEffect()
}