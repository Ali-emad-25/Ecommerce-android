package com.example.ecommerceapp.ui.feature.commerce.domain.utility
sealed interface Resource<out T> {

    data object Initial : Resource<Nothing>

    data object Loading : Resource<Nothing>

    data class Success<T>(val data: T) : Resource<T>

    data class Error(val errorMessage: String) : Resource<Nothing>
}
