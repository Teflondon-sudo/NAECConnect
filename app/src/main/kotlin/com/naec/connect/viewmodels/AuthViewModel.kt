package com.naec.connect.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

sealed class AuthState {
    data object Idle : AuthState()
    data object Loading : AuthState()
    data object Success : AuthState()
    data class Error(val message: String) : AuthState()
}

@HiltViewModel
class AuthViewModel @Inject constructor() : ViewModel() {
    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()
    private val validStaffDomains = listOf("nigatom.gov.ng", "ntc.nigatom.gov.ng")

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            try {
                // Simulate login delay
                kotlinx.coroutines.delay(2000)
                
                // In a real app, this would call an API
                if (email.isNotBlank() && password.isNotBlank() && isOfficialStaffEmail(email)) {
                    _authState.value = AuthState.Success
                } else {
                    _authState.value = AuthState.Error("Invalid email or password")
                }
            } catch (e: Exception) {
                _authState.value = AuthState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun loginWithBiometric() {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            try {
                kotlinx.coroutines.delay(1500)
                _authState.value = AuthState.Success
            } catch (e: Exception) {
                _authState.value = AuthState.Error(e.message ?: "Biometric auth failed")
            }
        }
    }

    fun signUp(
        fullName: String,
        email: String,
        department: String,
        role: String,
        password: String,
        confirmPassword: String
    ) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            kotlinx.coroutines.delay(1800)
            if (fullName.isBlank() || email.isBlank() || department.isBlank() || password.isBlank() || confirmPassword.isBlank()) {
                _authState.value = AuthState.Error("Please complete all fields.")
                return@launch
            }
            if (!isOfficialStaffEmail(email)) {
                _authState.value = AuthState.Error("Please use an official staff email.")
                return@launch
            }
            if (password != confirmPassword) {
                _authState.value = AuthState.Error("Passwords do not match.")
                return@launch
            }
            _authState.value = AuthState.Success
        }
    }

    private fun isOfficialStaffEmail(email: String): Boolean {
        return validStaffDomains.any { domain ->
            email.trim().lowercase().endsWith("@$domain")
        }
    }

    fun logout() {
        _authState.value = AuthState.Idle
    }
}
