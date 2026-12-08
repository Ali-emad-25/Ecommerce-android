package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.data.AuthRepository
import com.example.data.local.SessionPreferences
import com.example.data.remote.RouteApiClient
import com.example.ui.auth.AuthNavigationEvent
import com.example.ui.auth.AuthViewModel
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.SignInScreen
import com.example.ui.screens.SignUpScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.theme.RouteTheme

object RouteDestinations {
    const val ROUTE_SPLASH = "splash"
    const val ROUTE_SIGN_IN = "sign_in"
    const val ROUTE_SIGN_UP = "sign_up"
    const val ROUTE_HOME = "home"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
        )

        val sessionPreferences = SessionPreferences(applicationContext)
        val authRepository = AuthRepository(
            authApi = RouteApiClient.authApi,
            sessionPreferences = sessionPreferences,
        )

        setContent {
            RouteTheme {
                RouteApp(authRepository = authRepository)
            }
        }
    }
}

@Composable
fun RouteApp(authRepository: AuthRepository) {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel(
        factory = AuthViewModel.Factory(authRepository),
    )

    val signInState by authViewModel.signInState.collectAsStateWithLifecycle()
    val signUpState by authViewModel.signUpState.collectAsStateWithLifecycle()
    val forgotPasswordState by authViewModel.forgotPasswordState.collectAsStateWithLifecycle()
    val activeSession by authViewModel.activeSession.collectAsStateWithLifecycle()
    val isSessionLoaded by authViewModel.isSessionLoaded.collectAsStateWithLifecycle()

    LaunchedEffect(authViewModel) {
        authViewModel.navigationEvents.collect { event ->
            when (event) {
                AuthNavigationEvent.NavigateToHome -> {
                    navController.navigate(RouteDestinations.ROUTE_HOME) {
                        popUpTo(RouteDestinations.ROUTE_SIGN_IN) { inclusive = true }
                        launchSingleTop = true
                    }
                }
                AuthNavigationEvent.NavigateToSignIn -> {
                    navController.navigate(RouteDestinations.ROUTE_SIGN_IN) {
                        popUpTo(0) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = RouteDestinations.ROUTE_SPLASH,
        enterTransition = { fadeIn(animationSpec = tween(250)) },
        exitTransition = { fadeOut(animationSpec = tween(150)) },
        modifier = Modifier.fillMaxSize(),
    ) {
        composable(RouteDestinations.ROUTE_SPLASH) {
            SplashScreen(
                isSessionLoaded = isSessionLoaded,
                isAuthenticated = activeSession != null,
                onContinue = { authenticated ->
                    val target = if (authenticated) {
                        RouteDestinations.ROUTE_HOME
                    } else {
                        RouteDestinations.ROUTE_SIGN_IN
                    }
                    navController.navigate(target) {
                        popUpTo(RouteDestinations.ROUTE_SPLASH) { inclusive = true }
                        launchSingleTop = true
                    }
                },
            )
        }

        composable(RouteDestinations.ROUTE_SIGN_IN) {
            SignInScreen(
                state = signInState,
                forgotPasswordState = forgotPasswordState,
                onUserNameChange = authViewModel::onSignInUserNameChange,
                onPasswordChange = authViewModel::onSignInPasswordChange,
                onTogglePasswordVisibility = authViewModel::onToggleSignInPasswordVisibility,
                onLoginClick = authViewModel::submitSignIn,
                onCreateAccountClick = {
                    navController.navigate(RouteDestinations.ROUTE_SIGN_UP) {
                        launchSingleTop = true
                    }
                },
                onForgotPasswordClick = authViewModel::openForgotPassword,
                onForgotPasswordDismiss = authViewModel::dismissForgotPassword,
                onForgotPasswordEmailChange = authViewModel::onForgotPasswordEmailChange,
                onForgotPasswordCodeChange = authViewModel::onForgotPasswordCodeChange,
                onForgotPasswordNewPasswordChange = authViewModel::onForgotPasswordNewPasswordChange,
                onToggleForgotPasswordVisibility = authViewModel::onToggleForgotPasswordVisibility,
                onSubmitForgotPasswordStep = authViewModel::submitForgotPasswordStep,
            )
        }

        composable(RouteDestinations.ROUTE_SIGN_UP) {
            SignUpScreen(
                state = signUpState,
                onFullNameChange = authViewModel::onSignUpFullNameChange,
                onMobileNumberChange = authViewModel::onSignUpMobileChange,
                onEmailChange = authViewModel::onSignUpEmailChange,
                onPasswordChange = authViewModel::onSignUpPasswordChange,
                onTogglePasswordVisibility = authViewModel::onToggleSignUpPasswordVisibility,
                onSignUpClick = authViewModel::submitSignUp,
                onSignInLinkClick = { navController.popBackStack() },
            )
        }

        composable(RouteDestinations.ROUTE_HOME) {
            HomeScreen(
                session = activeSession,
                onSignOutClick = authViewModel::signOut,
            )
        }
    }
}
