package com.example.ecommerceapp.ui.feature.auth.ui.register

import android.widget.Toast
import androidx.compose.foundation.background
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
import com.example.ecommerceapp.ui.feature.auth.ui.login.EndSection
import com.example.ecommerceapp.ui.feature.auth.ui.login.TopLogoSection
import com.example.ecommerceapp.ui.feature.commerce.domain.utility.Resource
import com.example.ecommerceapp.ui.theme.RouteFieldIcon

@Composable
fun RegisterScreen(
    modifier: Modifier = Modifier,
    onRegisterClick: () -> Unit,
    onLoginClick: () -> Unit,
    viewModel: RegisterViewModel = hiltViewModel()
) {
    val colorScheme = MaterialTheme.colorScheme
    val state by viewModel.states.collectAsStateWithLifecycle()
    val context = LocalContext.current

    var nameError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var phoneError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var rePasswordError by remember { mutableStateOf<String?>(null) }
    var isPasswordVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.effects.collect { effect ->
            when (effect) {
                is RegisterEffects.ShowToast ->
                    Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()

                RegisterEffects.OnNavigateToHome -> onRegisterClick()
                RegisterEffects.OnNavigateToLogin -> onLoginClick()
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
        Spacer(modifier = Modifier.height(75.dp))

        TopLogoSection(modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(37.dp))

        CustomTextField(
            value = state.name,
            onValueChange = {
                viewModel.onIntent(RegisterIntent.NameChanged(name = it))
                nameError = null
            },
            label = "Full Name",
            hintText = "enter your full name",
            colorScheme = colorScheme,
            errorMessage = nameError,
            supportingText = { ErrorText(error = nameError, color = colorScheme.error) }
        )

        Spacer(modifier = Modifier.height(26.dp))

        CustomTextField(
            value = state.phone,
            onValueChange = {
                viewModel.onIntent(RegisterIntent.PhoneChanged(phone = it))
                phoneError = null
            },
            label = "Mobile Number",
            hintText = "enter your mobile number",
            colorScheme = colorScheme,
            errorMessage = phoneError,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            supportingText = { ErrorText(error = phoneError, color = colorScheme.error) }
        )

        Spacer(modifier = Modifier.height(26.dp))

        CustomTextField(
            value = state.email,
            onValueChange = {
                viewModel.onIntent(RegisterIntent.EmailChanged(email = it))
                emailError = null
            },
            label = "E-mail address",
            hintText = "enter your email address",
            colorScheme = colorScheme,
            errorMessage = emailError,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            supportingText = { ErrorText(error = emailError, color = colorScheme.error) }
        )

        Spacer(modifier = Modifier.height(26.dp))

        CustomTextField(
            value = state.password,
            onValueChange = {
                viewModel.onIntent(RegisterIntent.PasswordChanged(password = it))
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

        Spacer(modifier = Modifier.height(26.dp))

        CustomTextField(
            value = state.rePassword,
            onValueChange = {
                viewModel.onIntent(RegisterIntent.RePasswordChanged(rePassword = it))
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

        if (state.registerState is Resource.Loading) {
            CircularProgressIndicator(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(vertical = 8.dp),
                color = colorScheme.secondary
            )
        }

        if (state.registerState is Resource.Error) {
            Text(
                text = (state.registerState as Resource.Error).errorMessage,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodySmall,
                color = colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(51.dp))

        CustomElevatedButton(
            text = "Sign up",
            colorScheme = colorScheme,
            onClick = {
                nameError = AppValidators.validateName(state.name)
                emailError = AppValidators.validateEmail(state.email)
                phoneError = AppValidators.validatePhone(state.phone)
                passwordError = AppValidators.validatePassword(state.password)
                rePasswordError = AppValidators.validateRePassword(state.password, state.rePassword)

                val isValid = nameError == null && emailError == null && phoneError == null &&
                    passwordError == null && rePasswordError == null
                if (isValid) {
                    viewModel.onIntent(RegisterIntent.OnRegisterClicked)
                }
            }
        )

        Spacer(modifier = Modifier.height(26.dp))

        EndSection(
            text1 = "Already have an account? ",
            text2 = "Login",
            onCreateAccountClick = { viewModel.onIntent(RegisterIntent.OnLoginClicked) },
            colorScheme = colorScheme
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
