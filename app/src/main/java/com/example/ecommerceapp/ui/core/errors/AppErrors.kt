package com.example.ecommerceapp.ui.core.errors
sealed class AppErrors(val errorMessage: String) {

    class NetworkError : AppErrors("Please check your internet connection")

    class ServerError(message: String) : AppErrors(message)

    class UnknownError(message: String) : AppErrors(message)
}
