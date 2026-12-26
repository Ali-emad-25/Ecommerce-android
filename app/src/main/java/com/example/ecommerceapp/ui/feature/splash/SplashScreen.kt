package com.example.ecommerceapp.ui.feature.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.ecommerceapp.R
import com.example.ecommerceapp.ui.feature.auth.ui.MainEffects
import com.example.ecommerceapp.ui.feature.auth.ui.MainViewModel
import kotlinx.coroutines.delay

private const val SPLASH_DELAY_MS = 3000L

@Composable
fun SplashScreen(
    onNavigateToLogin: () -> Unit,
    onNavigateToHome: () -> Unit,
    viewModel: MainViewModel = hiltViewModel()
) {
    LaunchedEffect(key1 = Unit) {
        viewModel.checkToken()

        delay(timeMillis = SPLASH_DELAY_MS)

        viewModel.effects.collect { effect ->
            when (effect) {
                MainEffects.OnNavigateToLogin -> onNavigateToLogin()
                MainEffects.OnNavigateToHome -> onNavigateToHome()
            }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.splash_screen),
            contentDescription = "splash",
            modifier = Modifier.fillMaxSize()
        )
    }
}
