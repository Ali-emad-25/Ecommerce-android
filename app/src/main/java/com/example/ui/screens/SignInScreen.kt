package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.auth.ForgotPasswordStep
import com.example.ui.auth.ForgotPasswordUiState
import com.example.ui.auth.SignInUiState
import com.example.ui.components.RouteLogo
import com.example.ui.components.RoutePrimaryButton
import com.example.ui.components.RouteTextField
import com.example.ui.theme.RouteBlue
import com.example.ui.theme.SuccessGreen

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SignInScreen(
    state: SignInUiState,
    forgotPasswordState: ForgotPasswordUiState,
    onUserNameChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onTogglePasswordVisibility: () -> Unit,
    onLoginClick: () -> Unit,
    onCreateAccountClick: () -> Unit,
    onForgotPasswordClick: () -> Unit,
    onForgotPasswordDismiss: () -> Unit,
    onForgotPasswordEmailChange: (String) -> Unit,
    onForgotPasswordCodeChange: (String) -> Unit,
    onForgotPasswordNewPasswordChange: (String) -> Unit,
    onToggleForgotPasswordVisibility: () -> Unit,
    onSubmitForgotPasswordStep: () -> Unit,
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
                .padding(top = 48.dp, bottom = 32.dp),
        ) {
            // Route Brand Wordmark
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxWidth(),
            ) {
                RouteLogo(width = 220.dp)
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Greeting Section
            Text(
                text = stringResource(id = R.string.sign_in_greeting_title),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onPrimary,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = stringResource(id = R.string.sign_in_greeting_subtitle),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onPrimary,
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Status or form-level feedback
            AnimatedVisibility(visible = state.statusMessageRes != null) {
                state.statusMessageRes?.let { msgRes ->
                    Surface(
                        color = SuccessGreen,
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                    ) {
                        Text(
                            text = stringResource(id = msgRes),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        )
                    }
                }
            }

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

            // Sign In Form
            RouteTextField(
                label = stringResource(id = R.string.label_user_name),
                value = state.userName,
                onValueChange = onUserNameChange,
                placeholder = stringResource(id = R.string.placeholder_user_name),
                inputTestTag = "signin_username_input",
                errorMessage = state.userNameErrorRes?.let { stringResource(id = it) },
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
                inputTestTag = "signin_password_input",
                isPassword = true,
                passwordVisible = state.passwordVisible,
                onTogglePasswordVisibility = onTogglePasswordVisibility,
                toggleTestTag = "signin_toggle_password_button",
                errorMessage = state.passwordErrorRes?.let { stringResource(id = it) },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done,
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        focusManager.clearFocus()
                        onLoginClick()
                    },
                ),
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.End,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Box(
                    contentAlignment = Alignment.CenterEnd,
                    modifier = Modifier
                        .clip(MaterialTheme.shapes.small)
                        .clickable(onClick = onForgotPasswordClick)
                        .minimumInteractiveComponentSize()
                        .padding(horizontal = 4.dp, vertical = 8.dp)
                        .testTag("forgot_password_button"),
                ) {
                    Text(
                        text = stringResource(id = R.string.action_forgot_password),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onPrimary,
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            RoutePrimaryButton(
                text = stringResource(id = R.string.action_login),
                onClick = {
                    focusManager.clearFocus()
                    onLoginClick()
                },
                isLoading = state.isLoading,
                testTag = "login_button",
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Bottom Account Link
            FlowRow(
                horizontalArrangement = Arrangement.Center,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = stringResource(id = R.string.prompt_no_account),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.padding(vertical = 12.dp),
                )
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .clip(MaterialTheme.shapes.small)
                        .clickable(onClick = onCreateAccountClick)
                        .minimumInteractiveComponentSize()
                        .padding(horizontal = 4.dp, vertical = 12.dp)
                        .testTag("create_account_button"),
                ) {
                    Text(
                        text = stringResource(id = R.string.action_create_account),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimary,
                    )
                }
            }
        }
    }

    if (forgotPasswordState.isVisible) {
        ForgotPasswordDialog(
            state = forgotPasswordState,
            onDismiss = onForgotPasswordDismiss,
            onEmailChange = onForgotPasswordEmailChange,
            onCodeChange = onForgotPasswordCodeChange,
            onNewPasswordChange = onForgotPasswordNewPasswordChange,
            onTogglePasswordVisibility = onToggleForgotPasswordVisibility,
            onSubmit = onSubmitForgotPasswordStep,
        )
    }
}

@Composable
private fun ForgotPasswordDialog(
    state: ForgotPasswordUiState,
    onDismiss: () -> Unit,
    onEmailChange: (String) -> Unit,
    onCodeChange: (String) -> Unit,
    onNewPasswordChange: (String) -> Unit,
    onTogglePasswordVisibility: () -> Unit,
    onSubmit: () -> Unit,
) {
    val subtitleText = when (state.step) {
        ForgotPasswordStep.ENTER_EMAIL -> stringResource(id = R.string.forgot_password_subtitle)
        ForgotPasswordStep.VERIFY_CODE -> state.infoMessage
            ?: stringResource(id = R.string.forgot_password_code_subtitle)
        ForgotPasswordStep.NEW_PASSWORD -> stringResource(id = R.string.forgot_password_new_pass_subtitle)
    }
    val actionLabel = when (state.step) {
        ForgotPasswordStep.ENTER_EMAIL -> stringResource(id = R.string.action_send_code)
        ForgotPasswordStep.VERIFY_CODE -> stringResource(id = R.string.action_verify_code)
        ForgotPasswordStep.NEW_PASSWORD -> stringResource(id = R.string.action_reset_password)
    }
    val resolvedFormError = state.formErrorMessage
        ?: state.formErrorFallbackRes?.let { stringResource(id = it) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface,
        titleContentColor = MaterialTheme.colorScheme.onSurface,
        textContentColor = MaterialTheme.colorScheme.onSurface,
        title = {
            Text(
                text = stringResource(id = R.string.forgot_password_title),
                style = MaterialTheme.typography.headlineMedium,
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = subtitleText,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (!resolvedFormError.isNullOrBlank()) {
                    Text(
                        text = resolvedFormError,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.error,
                    )
                }

                when (state.step) {
                    ForgotPasswordStep.ENTER_EMAIL -> {
                        OutlinedTextField(
                            value = state.email,
                            onValueChange = onEmailChange,
                            label = { Text(stringResource(id = R.string.label_email_address)) },
                            placeholder = { Text(stringResource(id = R.string.placeholder_email_address)) },
                            singleLine = true,
                            isError = state.emailErrorRes != null,
                            supportingText = state.emailErrorRes?.let { err ->
                                { Text(stringResource(id = err)) }
                            },
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Email,
                                imeAction = ImeAction.Done,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("reset_email_input"),
                        )
                    }

                    ForgotPasswordStep.VERIFY_CODE -> {
                        OutlinedTextField(
                            value = state.resetCode,
                            onValueChange = onCodeChange,
                            label = { Text(stringResource(id = R.string.label_reset_code)) },
                            placeholder = { Text(stringResource(id = R.string.placeholder_reset_code)) },
                            singleLine = true,
                            isError = state.resetCodeErrorRes != null,
                            supportingText = state.resetCodeErrorRes?.let { err ->
                                { Text(stringResource(id = err)) }
                            },
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number,
                                imeAction = ImeAction.Done,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("reset_code_input"),
                        )
                    }

                    ForgotPasswordStep.NEW_PASSWORD -> {
                        OutlinedTextField(
                            value = state.newPassword,
                            onValueChange = onNewPasswordChange,
                            label = { Text(stringResource(id = R.string.label_new_password)) },
                            placeholder = { Text(stringResource(id = R.string.placeholder_new_password)) },
                            singleLine = true,
                            isError = state.passwordErrorRes != null,
                            supportingText = state.passwordErrorRes?.let { err ->
                                { Text(stringResource(id = err)) }
                            },
                            visualTransformation = if (state.passwordVisible) {
                                VisualTransformation.None
                            } else {
                                PasswordVisualTransformation()
                            },
                            trailingIcon = {
                                IconButton(onClick = onTogglePasswordVisibility) {
                                    Icon(
                                        imageVector = if (state.passwordVisible) {
                                            Icons.Outlined.Visibility
                                        } else {
                                            Icons.Outlined.VisibilityOff
                                        },
                                        contentDescription = stringResource(id = R.string.cd_toggle_password_visibility),
                                    )
                                }
                            },
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Password,
                                imeAction = ImeAction.Done,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("reset_new_password_input"),
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onSubmit,
                enabled = !state.isSubmitting,
                colors = ButtonDefaults.buttonColors(
                    containerColor = RouteBlue,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                ),
                modifier = Modifier.testTag("reset_password_confirm_button"),
            ) {
                if (state.isSubmitting) {
                    CircularProgressIndicator(
                        color = MaterialTheme.colorScheme.onPrimary,
                        strokeWidth = 2.dp,
                        modifier = Modifier.size(18.dp),
                    )
                } else {
                    Text(actionLabel)
                }
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.testTag("reset_password_cancel_button"),
            ) {
                Text(
                    text = stringResource(id = R.string.action_cancel),
                    color = RouteBlue,
                )
            }
        },
    )
}
