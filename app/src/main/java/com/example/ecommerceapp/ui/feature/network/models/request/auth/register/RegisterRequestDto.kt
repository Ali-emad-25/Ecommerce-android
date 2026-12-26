package com.example.ecommerceapp.ui.feature.network.models.request.auth.register

data class RegisterRequestDto(
    val name: String,
    val email: String,
    val password: String,
    val rePassword: String,
    val phone: String
)
