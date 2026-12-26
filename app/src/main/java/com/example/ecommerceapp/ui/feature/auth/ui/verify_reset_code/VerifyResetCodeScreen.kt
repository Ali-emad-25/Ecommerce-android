package com.example.ecommerceapp.ui.feature.auth.ui.verify_reset_code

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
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

@Composable
fun VerifyResetCodeScreen(
    modifier: Modifier = Modifier,
    onBackToLogin: () -> Unit,
    onCodeVerified: (String) -> Unit,
    viewModel: VerifyResetCodeViewModel = hiltViewModel()
) {
    val colorScheme = MaterialTheme.colorScheme
    val state by viewModel.states.collectAsStateWithLifecycle()
    val context = LocalContext.current

    var codeError by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        viewModel.effects.collect { effect ->
            when (effect) {
                is VerifyResetCodeEffects.ShowToast ->
                    Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()

                is VerifyResetCodeEffects.OnNavigateToResetPassword -> onCodeVerified(effect.email)
                VerifyResetCodeEffects.OnNavigateToLogin -> onBackToLogin()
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
            text = "Verify Reset Code",
            style = MaterialTheme.typography.headlineSmall,
            color = colorScheme.secondary
        )
        Text(
            text = "Please enter the code we sent to your email",
            style = MaterialTheme.typography.bodyMedium,
            color = colorScheme.secondary
        )

        Spacer(modifier = Modifier.height(32.dp))

        CustomTextField(
            value = state.code,
            onValueChange = { newValue ->
                viewModel.onIntent(VerifyResetCodeIntent.CodeChanged(code = newValue))
                codeError = null
            },
            label = "Reset Code",
            hintText = "enter the code",
            colorScheme = colorScheme,
            errorMessage = codeError,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            supportingText = { ErrorText(error = codeError, color = colorScheme.error) }
        )

        if (state.verifyState is Resource.Loading) {
            CircularProgressIndicator(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(vertical = 8.dp),
                color = colorScheme.secondary
            )
        }

        if (state.verifyState is Resource.Error) {
            Text(
                text = (state.verifyState as Resource.Error).errorMessage,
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
            text = "Verify Code",
            colorScheme = colorScheme,
            onClick = {
                codeError = AppValidators.validateResetCode(state.code)
                if (codeError == null) {
                    viewModel.onIntent(VerifyResetCodeIntent.OnVerifyClicked)
                }
            }
        )

        Spacer(modifier = Modifier.height(26.dp))

        Text(
            text = "Back to Login",
            modifier = Modifier
                .fillMaxWidth()
                .clickable { viewModel.onIntent(VerifyResetCodeIntent.OnBackToLoginClicked) },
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
