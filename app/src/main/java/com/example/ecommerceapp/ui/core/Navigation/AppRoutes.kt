package com.example.ecommerceapp.ui.core.Navigation

import kotlinx.serialization.Serializable

@Serializable
data object SplashRoute

@Serializable
data object LoginRoute

@Serializable
data object RegisterRoute

@Serializable
data object ForgotPasswordRoute

@Serializable
data class VerifyResetCodeRoute(val email: String)

@Serializable
data class ResetPasswordRoute(val email: String)

@Serializable
data object HomeRoute
