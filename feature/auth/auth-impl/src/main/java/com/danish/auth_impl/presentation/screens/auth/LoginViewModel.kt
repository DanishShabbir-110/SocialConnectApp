package com.danish.auth_impl.presentation.screens.auth

import androidx.lifecycle.viewModelScope
import com.danish.auth.repository.AuthRepository
import com.danish.shared.base.BaseEffects
import com.danish.shared.base.BaseEffectsOfBaseViewModel
import com.danish.shared.base.BaseEvents
import com.danish.shared.base.BaseStates
import com.danish.shared.base.BaseViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class LoginViewModel(
    private val repository: AuthRepository
): BaseViewModel<LoginState, LoginEffect, LoginEvent>(LoginState()) {
    override fun onEvent(event: LoginEvent) {
        when(event){
            LoginEvent.LoginClicked -> {
                login()
            }
            is LoginEvent.PasswordChanged ->{
                updateState {
                    copy(
                        password = event.password,
                        errorMessage = null
                    )
                }
            }
            LoginEvent.TogglePasswordVisibility ->{
                updateState {
                    copy(isPasswordVisible = !isPasswordVisible)
                }
            }
            is LoginEvent.UsernameChanged ->{
                updateState {
                    copy(
                        userName=event.username,
                        errorMessage = null
                    )
                }
            }
        }
    }

    private fun login(){
        val currentState = uiState.value
        if(currentState.isLoading) return
        val username=currentState.userName.trim()
        val password=currentState.password
        if(username.isBlank()||password.isBlank()){
            updateState {
                copy(
                    errorMessage = "Username and password are required"
                )
            }
            return
        }
        viewModelScope.launch {
            updateState {
                copy(
                    isLoading = true,
                    errorMessage = null
                )
            }
            try{
                repository.login(username,password)
                emitBaseEffect(BaseEffectsOfBaseViewModel.ShowToast("Login successful!"))
            }catch (e: CancellationException){
                throw e
            }catch (e: Exception) {
                updateState {
                    copy(
                        errorMessage = e.message ?: "Login failed"
                    )
                }

            }finally {
                updateState {
                    copy(isLoading = false)
                }
            }
        }
    }
}

data class LoginState(
    override val isLoading: Boolean=false,
    override val errorMessage: String?=null,
    val userName: String="",
    val password: String="",
    val isPasswordVisible: Boolean=false
): BaseStates

sealed class LoginEvent: BaseEvents{
    data class UsernameChanged(val username: String): LoginEvent()
    data class PasswordChanged(val password: String): LoginEvent()
    data object TogglePasswordVisibility: LoginEvent()
    data object LoginClicked: LoginEvent()
}

sealed class LoginEffect: BaseEffects {
    data object NavigateToFeed:LoginEffect()
}