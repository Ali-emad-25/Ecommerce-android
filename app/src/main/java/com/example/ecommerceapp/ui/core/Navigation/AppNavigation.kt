package com.example.ecommerceapp.ui.core.Navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ecommerceapp.ui.feature.auth.ui.forgot_password.ForgotPasswordScreen
import com.example.ecommerceapp.ui.feature.auth.ui.login.LoginScreen
import com.example.ecommerceapp.ui.feature.auth.ui.reset_password.ResetPasswordScreen
import com.example.ecommerceapp.ui.feature.auth.ui.verify_reset_code.VerifyResetCodeScreen
import com.example.ecommerceapp.ui.feature.auth.ui.register.RegisterScreen
import com.example.ecommerceapp.ui.feature.commerce.ui.screens.main.MainTabScreen
import com.example.ecommerceapp.ui.feature.splash.SplashScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = SplashRoute,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }
    ) {
        composable<SplashRoute> {
            SplashScreen(
                onNavigateToLogin = {
                    navController.navigate(LoginRoute) {
                        popUpTo<SplashRoute> { inclusive = true }
                    }
                },
                onNavigateToHome = {
                    navController.navigate(HomeRoute) {
                        popUpTo<SplashRoute> { inclusive = true }
                    }
                }
            )
        }

        composable<LoginRoute> {
            LoginScreen(
                onLoginClick = {
                    navController.navigate(HomeRoute) {
                        popUpTo<LoginRoute> { inclusive = true }
                    }
                },
                onCreateAccountClick = {
                    navController.navigate(RegisterRoute)
                },
                onForgotPasswordClick = {
                    navController.navigate(ForgotPasswordRoute)
                }
            )
        }

        composable<RegisterRoute> {
            RegisterScreen(
                onRegisterClick = {
                    navController.navigate(HomeRoute) {
                        popUpTo<LoginRoute> { inclusive = true }
                    }
                },
                onLoginClick = {
                    navController.popBackStack()
                }
            )
        }

        composable<ForgotPasswordRoute> {
            ForgotPasswordScreen(
                onBackToLogin = {
                    navController.popBackStack()
                },
                onCodeSent = { email ->
                    navController.navigate(VerifyResetCodeRoute(email = email))
                }
            )
        }

        // not from the videos: forgot password step 2 and step 3
        composable<VerifyResetCodeRoute> {
            VerifyResetCodeScreen(
                onBackToLogin = {
                    navController.navigate(LoginRoute) {
                        popUpTo<LoginRoute> { inclusive = true }
                    }
                },
                onCodeVerified = { email ->
                    navController.navigate(ResetPasswordRoute(email = email))
                }
            )
        }

        composable<ResetPasswordRoute> {
            ResetPasswordScreen(
                onBackToLogin = {
                    navController.navigate(LoginRoute) {
                        popUpTo<LoginRoute> { inclusive = true }
                    }
                },
                onPasswordReset = {
                    navController.navigate(LoginRoute) {
                        popUpTo<LoginRoute> { inclusive = true }
                    }
                }
            )
        }

        composable<HomeRoute> {
            MainTabScreen(
                onLogoutClick = {
                    navController.navigate(LoginRoute) {
                        popUpTo<HomeRoute> { inclusive = true }
                    }
                }
            )
        }
    }
}
