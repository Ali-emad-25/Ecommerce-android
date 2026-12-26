package com.example.ecommerceapp.ui.feature.network.models.response.auth

data class AuthResponseDto(
    val message: String? = null,
    val token: String? = null,
    val user: UserDto? = null
)
