package com.example.ecommerceapp.ui.feature.auth.domain.entity.register

data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String,
    val rePassword: String,
    val phone: String
)
