package com.example.ecommerceapp.ui.feature.auth.ui.reset_password

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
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
import com.example.ecommerceapp.ui.core.utils.AppValidators
import com.example.ecommerceapp.ui.feature.auth.ui.login.TopLogoSection
import com.example.ecommerceapp.ui.feature.commerce.domain.utility.Resource
import com.example.ecommerceapp.ui.theme.RouteFieldIcon

@Composable
fun ResetPasswordScreen(
    modifier: Modifier = Modifier,
    onBackToLogin: () -> Unit,
    onPasswordReset: () -> Unit,
    viewModel: ResetPasswordViewModel = hiltViewModel()
) {
    val colorScheme = MaterialTheme.colorScheme
    val state by viewModel.states.collectAsStateWithLifecycle()
    val context = LocalContext.current

    var passwordError by remember { mutableStateOf<String?>(null) }
    var rePasswordError by remember { mutableStateOf<String?>(null) }
    var isPasswordVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.effects.collect { effect ->
            when (effect) {
                is ResetPasswordEffects.ShowToast ->
                    Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()

                ResetPasswordEffects.OnNavigateToLogin -> onPasswordReset()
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

        Spacer(modifier = Modifier.height(71.dp))

        Text(
            text = "New Password",
            style = MaterialTheme.typography.headlineSmall,
            color = colorScheme.secondary
        )
        Text(
            text = "Please enter your new password",
            style = MaterialTheme.typography.bodyMedium,
            color = colorScheme.secondary
        )

        Spacer(modifier = Modifier.height(32.dp))

        CustomTextField(
            value = state.password,
            onValueChange = { newValue ->
                viewModel.onIntent(ResetPasswordIntent.PasswordChanged(password = newValue))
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

        Spacer(modifier = Modifier.height(27.dp))

        CustomTextField(
            value = state.rePassword,
            onValueChange = { newValue ->
                viewModel.onIntent(ResetPasswordIntent.RePasswordChanged(rePassword = newValue))
                rePasswordError = null
            },
            label = "Re-Password",
            hintText = "enter your re-password",
            colorScheme = colorScheme,
            errorMessage = rePasswordError,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = if (isPasswordVisible) {
                VisualTransformation.None
            } else {
                PasswordVisualTransformation()
            },
            supportingText = { ErrorText(error = rePasswordError, color = colorScheme.error) }
        )

        if (state.resetState is Resource.Loading) {
            CircularProgressIndicator(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(vertical = 8.dp),
                color = colorScheme.secondary
            )
        }

        if (state.resetState is Resource.Error) {
            Text(
                text = (state.resetState as Resource.Error).errorMessage,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodySmall,
                color = colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        CustomElevatedButton(
            text = "Reset Password",
            colorScheme = colorScheme,
            onClick = {
                passwordError = AppValidators.validatePassword(state.password)
                rePasswordError = AppValidators.validateRePassword(
                    password = state.password,
                    rePassword = state.rePassword
                )
                if (passwordError == null && rePasswordError == null) {
                    viewModel.onIntent(ResetPasswordIntent.OnResetClicked)
                }
            }
        )

        Spacer(modifier = Modifier.height(26.dp))

        Text(
            text = "Back to Login",
            modifier = Modifier
                .fillMaxWidth()
                .clickable { viewModel.onIntent(ResetPasswordIntent.OnBackToLoginClicked) },
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.labelMedium,
            color = colorScheme.secondary
        )

        Spacer(modifier = Modifier.height(24.dp))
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
