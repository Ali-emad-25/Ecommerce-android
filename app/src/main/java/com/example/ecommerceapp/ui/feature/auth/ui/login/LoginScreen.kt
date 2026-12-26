package com.example.ecommerceapp.ui.feature.auth.ui.login

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ecommerceapp.ui.core.components.CustomElevatedButton
import com.example.ecommerceapp.ui.core.components.CustomTextField
import com.example.ecommerceapp.ui.core.components.RouteLogo
import com.example.ecommerceapp.ui.core.utils.AppValidators
import com.example.ecommerceapp.ui.feature.commerce.domain.utility.Resource
import com.example.ecommerceapp.ui.theme.RouteFieldIcon

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    onLoginClick: () -> Unit,
    onCreateAccountClick: () -> Unit,
    onForgotPasswordClick: () -> Unit,
    viewModel: LoginViewModel = hiltViewModel()
) {
    val colorScheme = MaterialTheme.colorScheme
    val state by viewModel.states.collectAsStateWithLifecycle()
    val context = LocalContext.current

    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var isPasswordVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.effects.collect { effect ->
            when (effect) {
                is LoginEffects.ShowToast ->
                    Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()

                LoginEffects.OnNavigateToHome -> onLoginClick()
                LoginEffects.OnNavigateToRegister -> onCreateAccountClick()
                LoginEffects.OnNavigateToForgotPassword -> onForgotPasswordClick()
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = colorScheme.primary)
            .verticalScroll(rememberScrollState())
            .navigationBarsPadding()
            .padding(horizontal = 15.dp)
    ) {
        Spacer(modifier = Modifier.height(82.dp))

        TopLogoSection(modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(68.dp))

        Text(
            text = "Welcome Back To Route",
            style = MaterialTheme.typography.headlineSmall,
            color = colorScheme.secondary
        )
        Text(
            text = "Please sign in with your mail",
            style = MaterialTheme.typography.bodyMedium,
            color = colorScheme.secondary
        )

        Spacer(modifier = Modifier.height(30.dp))

        CustomTextField(
            value = state.email,
            onValueChange = { newValue ->
                viewModel.onIntent(LoginIntent.EmailChanged(email = newValue))
                emailError = null
            },
            label = "E-mail Address",
            hintText = "enter your email address",
            colorScheme = colorScheme,
            errorMessage = emailError,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            supportingText = { ErrorText(error = emailError, color = colorScheme.error) }
        )

        Spacer(modifier = Modifier.height(26.dp))

        CustomTextField(
            value = state.password,
            onValueChange = { newValue ->
                viewModel.onIntent(LoginIntent.PasswordChanged(password = newValue))
                passwordError = null
            },
            label = "Password",
            hintText = "enter your password",
            colorScheme = colorScheme,
            errorMessage = passwordError,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = if (isPasswordVisible) {
                VisualTransformation.None
            } else {
                PasswordVisualTransformation()
            },
            trailingIcon = {
                IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                    Icon(
                        imageVector = if (isPasswordVisible) {
                            Icons.Outlined.Visibility
                        } else {
                            Icons.Outlined.VisibilityOff
                        },
                        contentDescription = "Show password",
                        modifier = Modifier.size(22.dp),
                        tint = RouteFieldIcon
                    )
                }
            },
            supportingText = { ErrorText(error = passwordError, color = colorScheme.error) }
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Forgot password",
            modifier = Modifier
                .fillMaxWidth()
                .clickable { viewModel.onIntent(LoginIntent.OnForgotPasswordClicked) },
            textAlign = TextAlign.End,
            style = MaterialTheme.typography.labelMedium,
            color = colorScheme.secondary
        )

        if (state.loginState is Resource.Loading) {
            CircularProgressIndicator(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(vertical = 8.dp),
                color = colorScheme.secondary
            )
        }

        if (state.loginState is Resource.Error) {
            Text(
                text = (state.loginState as Resource.Error).errorMessage,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodySmall,
                color = colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(47.dp))

        CustomElevatedButton(
            text = "Login",
            colorScheme = colorScheme,
            onClick = {
                emailError = AppValidators.validateEmail(state.email)
                passwordError = AppValidators.validatePassword(state.password)
                if (emailError == null && passwordError == null) {
                    viewModel.onIntent(LoginIntent.OnLoginClicked)
                }
            }
        )

        Spacer(modifier = Modifier.height(26.dp))

        EndSection(
            text1 = "Don't have an account? ",
            text2 = "Create Account",
            onCreateAccountClick = {
                viewModel.onIntent(LoginIntent.OnCreateAccountClicked)
            },
            colorScheme = colorScheme
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun TopLogoSection(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        RouteLogo(width = 217.dp)
    }
}

@Composable
fun EndSection(
    text1: String,
    text2: String,
    onCreateAccountClick: () -> Unit,
    colorScheme: androidx.compose.material3.ColorScheme
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = text1 + text2,
            modifier = Modifier.clickable { onCreateAccountClick() },
            style = MaterialTheme.typography.labelMedium,
            color = colorScheme.secondary
        )
        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
private fun ErrorText(error: String?, color: androidx.compose.ui.graphics.Color) {
    error?.let {
        Text(
            text = it,
            modifier = Modifier.padding(top = 6.dp),
            style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Normal, color = color)
        )
    }
}
