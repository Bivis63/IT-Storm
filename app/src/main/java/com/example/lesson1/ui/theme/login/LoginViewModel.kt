package com.example.lesson1.ui.theme.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class LoginViewModel() : ViewModel() {
    var login by mutableStateOf("")
        private set
    var password by mutableStateOf("")
        private set
    var loginFailed by mutableStateOf(false)
        private set

    val isLoginError: Boolean
        get() = login.any {
            val block = Character.UnicodeBlock.of(it)
            block != Character.UnicodeBlock.CYRILLIC
        }

    val isPasswordError: Boolean
        get() = password.isNotEmpty() && (
                password.length < 6 ||
                        !password.any { it.isDigit() } ||
                        !password.any { it.isLetter() && it.code < 128 }
                )
    val isButtonEnabled: Boolean
        get() = login.isNotEmpty() && password.isNotEmpty() && !isLoginError && !isPasswordError

    fun updateLogin(newLogin: String) {
        login = newLogin
        loginFailed = false
    }

    fun updatePassword(newPassword: String) {
        password = newPassword
    }

    fun checkCredentials(){
       loginFailed = !(login == CORRECT_LOGIN && password == CORRECT_PASSWORD)
    }

    companion object {
        private const val CORRECT_LOGIN = "Купец"
        private const val CORRECT_PASSWORD = "1234pass"
    }
}