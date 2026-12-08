package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.auth.SignUpUiState
import com.example.ui.components.RouteLogo
import com.example.ui.components.RoutePrimaryButton
import com.example.ui.components.RouteTextField
import com.example.ui.theme.RouteBlue

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SignUpScreen(
    state: SignUpUiState,
    onFullNameChange: (String) -> Unit,
    onMobileNumberChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onTogglePasswordVisibility: () -> Unit,
    onSignUpClick: () -> Unit,
    onSignInLinkClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val focusManager = LocalFocusManager.current
    val scrollState = rememberScrollState()
    val resolvedFormError = state.formErrorMessage
        ?: state.formErrorFallbackRes?.let { stringResource(id = it) }

    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = modifier
            .fillMaxSize()
            .background(RouteBlue)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .imePadding(),
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 448.dp)
                .fillMaxWidth()
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp)
                .padding(top = 32.dp, bottom = 32.dp),
        ) {
            // Route Brand Wordmark
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxWidth(),
            ) {
                RouteLogo(width = 220.dp)
            }

            Spacer(modifier = Modifier.height(32.dp))

            AnimatedVisibility(visible = !resolvedFormError.isNullOrBlank()) {
                Surface(
                    color = MaterialTheme.colorScheme.errorContainer,
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                ) {
                    Text(
                        text = resolvedFormError.orEmpty(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    )
                }
            }

            RouteTextField(
                label = stringResource(id = R.string.label_full_name),
                value = state.fullName,
                onValueChange = onFullNameChange,
                placeholder = stringResource(id = R.string.placeholder_full_name),
                inputTestTag = "signup_fullname_input",
                errorMessage = state.fullNameErrorRes?.let { stringResource(id = it) },
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next,
                ),
            )

            Spacer(modifier = Modifier.height(24.dp))

            RouteTextField(
                label = stringResource(id = R.string.label_mobile_number),
                value = state.mobileNumber,
                onValueChange = onMobileNumberChange,
                placeholder = stringResource(id = R.string.placeholder_mobile_number),
                inputTestTag = "signup_mobile_input",
                errorMessage = state.mobileErrorRes?.let { stringResource(id = it) },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Phone,
                    imeAction = ImeAction.Next,
                ),
            )

            Spacer(modifier = Modifier.height(24.dp))

            RouteTextField(
                label = stringResource(id = R.string.label_email_address),
                value = state.email,
                onValueChange = onEmailChange,
                placeholder = stringResource(id = R.string.placeholder_email_address),
                inputTestTag = "signup_email_input",
                errorMessage = state.emailErrorRes?.let { stringResource(id = it) },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next,
                ),
            )

            Spacer(modifier = Modifier.height(24.dp))

            RouteTextField(
                label = stringResource(id = R.string.label_password),
                value = state.password,
                onValueChange = onPasswordChange,
                placeholder = stringResource(id = R.string.placeholder_password),
                inputTestTag = "signup_password_input",
                isPassword = true,
                passwordVisible = state.passwordVisible,
                onTogglePasswordVisibility = onTogglePasswordVisibility,
                toggleTestTag = "signup_toggle_password_button",
                errorMessage = state.passwordErrorRes?.let { stringResource(id = it) },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done,
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        focusManager.clearFocus()
                        onSignUpClick()
                    },
                ),
            )

            Spacer(modifier = Modifier.height(40.dp))

            RoutePrimaryButton(
                text = stringResource(id = R.string.action_sign_up),
                onClick = {
                    focusManager.clearFocus()
                    onSignUpClick()
                },
                isLoading = state.isLoading,
                testTag = "signup_button",
            )

            Spacer(modifier = Modifier.height(20.dp))

            FlowRow(
                horizontalArrangement = Arrangement.Center,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = stringResource(id = R.string.prompt_have_account),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.padding(vertical = 12.dp),
                )
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .clip(MaterialTheme.shapes.small)
                        .clickable(onClick = onSignInLinkClick)
                        .minimumInteractiveComponentSize()
                        .padding(horizontal = 4.dp, vertical = 12.dp)
                        .testTag("back_to_signin_button"),
                ) {
                    Text(
                        text = stringResource(id = R.string.action_sign_in_link),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimary,
                    )
                }
            }
        }
    }
}
