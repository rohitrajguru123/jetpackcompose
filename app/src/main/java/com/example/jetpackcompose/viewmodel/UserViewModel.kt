package com.example.jetpackcompose.screens

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.jetpackcompose.model.User
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import android.content.Context
import android.provider.ContactsContract
import com.example.jetpackcompose.model.PassUser
import com.example.jetpackcompose.util.EncryptedPrefsManager


open class UserViewModel : ViewModel() {

    val name = mutableStateOf("")
    val password = mutableStateOf("")

    val passwordcheck = mutableStateOf("")

    val nameError = mutableStateOf<String?>(null)
    val passwordError = mutableStateOf<String?>(null)

    private val userMap = mutableMapOf<String, User>()
    var currentUser = mutableStateOf<User?>(null)

    fun validateAndSave(context: Context, onResult: (Boolean) -> Unit) {
        nameError.value = null
        passwordError.value = null

        if (name.value.isBlank()) {
            nameError.value = "Name cannot be empty"
        }

        if (password.value.length < 6) {
            passwordError.value = "Password must be at least 6 characters"
        }

        if (nameError.value == null && passwordError.value == null) {
            val user = User(name.value, password.value)
            userMap[name.value] = user
            currentUser.value = user

            viewModelScope.launch {
                EncryptedPrefsManager.saveCredentials(context, name.value, password.value)
                EncryptedPrefsManager.setLoginState(context, true)
                onResult(true)
            }
        } else {
            onResult(false)
        }
    }

    //    fun passCheck(context: Context, onResult: (Boolean) -> Unit) {
//        viewModelScope.launch {
//            val savedPassword = DataStoreManager.getPassword(context)
//            val isCorrect = savedPassword == passwordcheck.value
//            onResult(isCorrect)
//        }
//    }
    fun passCheck(context: Context, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            passwordError.value = null

            val enteredPassword = passwordcheck.value

            if (enteredPassword.isBlank()) {
                passwordError.value = "Password cannot be empty"
                onResult(false)
                return@launch
            }

            val savedPassword = EncryptedPrefsManager.getPassword(context)

            if (savedPassword == enteredPassword) {
                onResult(true)
            } else {
                passwordError.value = "Incorrect password"
                onResult(false)
            }
        }
    }


    fun loadUserInfo(context: Context, onLoaded: () -> Unit = {}) {
        viewModelScope.launch {
            val savedName = EncryptedPrefsManager.getUserName(context)
            val savedPassword = EncryptedPrefsManager.getPassword(context)

            if (!savedName.isNullOrBlank() && !savedPassword.isNullOrBlank()) {
                currentUser.value = User(savedName, savedPassword)
            }

            onLoaded()
        }
    }

    fun logout(context: Context, onLoggedOut: () -> Unit) {
        viewModelScope.launch {
            EncryptedPrefsManager.clearCredentials(context)
            EncryptedPrefsManager.setLoginState(context, false)
            currentUser.value = null
            onLoggedOut()
        }
    }



}
