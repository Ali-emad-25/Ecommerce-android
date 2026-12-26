package com.example.ecommerceapp.di

import com.example.ecommerceapp.ui.feature.auth.data.data_source.local.AuthLocalDataSource
import com.example.ecommerceapp.ui.feature.auth.data.data_source.local.AuthLocalDataSourceImpl
import com.example.ecommerceapp.ui.feature.auth.data.data_source.remote.AuthRemoteDataSource
import com.example.ecommerceapp.ui.feature.auth.data.data_source.remote.AuthRemoteDataSourceImpl
import com.example.ecommerceapp.ui.feature.auth.data.repository.AuthRepositoryImpl
import com.example.ecommerceapp.ui.feature.auth.domain.repository.AuthRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class CommerceModule {

    @Binds
    abstract fun bindAuthRemoteDataSource(
        authRemoteDataSourceImpl: AuthRemoteDataSourceImpl
    ): AuthRemoteDataSource

    @Binds
    abstract fun bindAuthLocalDataSource(
        authLocalDataSourceImpl: AuthLocalDataSourceImpl
    ): AuthLocalDataSource

    @Binds
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository
}
