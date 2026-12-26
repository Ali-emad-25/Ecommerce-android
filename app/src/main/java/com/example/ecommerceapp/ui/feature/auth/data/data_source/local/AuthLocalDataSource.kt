package com.example.ecommerceapp.ui.feature.auth.data.data_source.local

import kotlinx.coroutines.flow.Flow

interface AuthLocalDataSource {

    val tokenFlow: Flow<String?>

    val isFirstTime: Flow<Boolean>

    suspend fun saveToken(token: String)

    suspend fun removeToken()

    suspend fun setFirstTimeCompleted()
}
