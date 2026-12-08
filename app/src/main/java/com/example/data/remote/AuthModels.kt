package com.example.data.remote

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class SignUpRequest(
    val name: String,
    val email: String,
    val password: String,
    val rePassword: String,
    val phone: String,
)

@JsonClass(generateAdapter = true)
data class SignInRequest(
    val email: String,
    val password: String,
)

@JsonClass(generateAdapter = true)
data class ForgotPasswordRequest(
    val email: String,
)

@JsonClass(generateAdapter = true)
data class VerifyResetCodeRequest(
    val resetCode: String,
)

@JsonClass(generateAdapter = true)
data class ResetPasswordRequest(
    val email: String,
    val newPassword: String,
)

@JsonClass(generateAdapter = true)
data class AuthUserDto(
    val name: String,
    val email: String,
    val role: String? = null,
)

@JsonClass(generateAdapter = true)
data class AuthResponse(
    val message: String? = null,
    val user: AuthUserDto? = null,
    val token: String? = null,
)

@JsonClass(generateAdapter = true)
data class ForgotPasswordResponse(
    val statusMsg: String? = null,
    val message: String? = null,
)

@JsonClass(generateAdapter = true)
data class VerifyResetCodeResponse(
    val status: String? = null,
    val message: String? = null,
)

@JsonClass(generateAdapter = true)
data class ResetPasswordResponse(
    val token: String? = null,
    val message: String? = null,
)
