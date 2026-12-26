package com.example.ecommerceapp.ui.feature.network.models.response.auth

data class VerifyTokenResponseDto(
    val message: String? = null,
    val decoded: DecodedTokenDto? = null
)

data class DecodedTokenDto(
    val id: String? = null,
    val name: String? = null,
    val role: String? = null,
    val iat: Long? = null,
    val exp: Long? = null
)
