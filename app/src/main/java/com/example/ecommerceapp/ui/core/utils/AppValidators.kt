package com.example.ecommerceapp.ui.core.utils

object AppValidators {

    private val emailRegex = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    private val phoneRegex = Regex("^01[0-9]{9}$")

    fun validateName(name: String): String? {
        return when {
            name.trim().isEmpty() -> "Please enter Name"
            name.trim().length < 3 -> "Name is too short"
            else -> null
        }
    }

    fun validateEmail(email: String): String? {
        return when {
            email.trim().isEmpty() -> "Please enter Email"
            !emailRegex.matches(email.trim()) -> "Please enter a valid Email"
            else -> null
        }
    }

    fun validatePhone(phone: String): String? {
        return when {
            phone.trim().isEmpty() -> "Please enter Phone"
            !phoneRegex.matches(phone.trim()) -> "Please enter a valid Phone"
            else -> null
        }
    }

    fun validatePassword(password: String): String? {
        return when {
            password.isEmpty() -> "Please enter Password"
            password.length < 6 -> "Password must be at least 6 characters"
            else -> null
        }
    }

    fun validateResetCode(code: String): String? {
        return when {
            code.trim().isEmpty() -> "Please enter the code"
            code.trim().length != 6 -> "Code must be 6 digits"
            else -> null
        }
    }

    fun validateRePassword(password: String, rePassword: String): String? {
        return when {
            rePassword.isEmpty() -> "Please enter Re-Password"
            rePassword != password -> "Password doesn't match"
            else -> null
        }
    }
}
