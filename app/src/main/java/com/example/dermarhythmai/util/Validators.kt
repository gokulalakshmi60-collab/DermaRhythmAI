package com.example.dermarhythmai.util

import android.util.Patterns

/**
 * Reusable form validation helpers for Login, Create Account, and Profile screens.
 */
object Validators {

    fun validateName(name: String): String? {
        val trimmed = name.trim()
        return when {
            trimmed.isEmpty() -> "Please enter your name"
            trimmed.length < 2 -> "Name must be at least 2 characters"
            else -> null
        }
    }

    fun validateEmail(email: String): String? {
        val trimmed = email.trim()
        return when {
            trimmed.isEmpty() -> "Please enter your email address"
            !Patterns.EMAIL_ADDRESS.matcher(trimmed).matches() ->
                "Please enter a valid email address"
            else -> null
        }
    }

    fun validatePassword(password: String): String? {
        return when {
            password.isEmpty() -> "Please enter a password"
            password.length < 6 -> "Password must be at least 6 characters"
            else -> null
        }
    }

    fun validateStrongPassword(password: String): String? {
        return when {
            password.isEmpty() -> "Please enter a password"
            password.length < 8 -> "Password must be at least 8 characters"
            else -> null
        }
    }

    fun validatePin(pin: String): String? {
        return when {
            pin.length != 4 || !pin.all { it.isDigit() } ->
                "Enter a 4-digit diary PIN"
            else -> null
        }
    }
}
