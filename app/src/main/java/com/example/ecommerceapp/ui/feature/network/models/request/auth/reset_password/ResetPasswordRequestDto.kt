package com.example.ecommerceapp.ui.feature.network.models.request.auth.reset_password

data class ResetPasswordRequestDto(
    val email: String,
    val newPassword: String
)
