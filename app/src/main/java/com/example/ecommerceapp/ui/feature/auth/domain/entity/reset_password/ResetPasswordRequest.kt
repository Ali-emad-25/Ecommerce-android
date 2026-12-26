package com.example.ecommerceapp.ui.feature.auth.domain.entity.reset_password

data class ResetPasswordRequest(
    val email: String,
    val newPassword: String
)
