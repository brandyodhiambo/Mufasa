/*
 * Copyright 2025 MUFASA DESIGN SYSTEM
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.brandyodhiambo.mufasa.designsystem.components.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Fingerprint
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.brandyodhiambo.mufasa.designsystem.components.button.MufasaButton
import com.brandyodhiambo.mufasa.designsystem.components.button.MufasaButtonVariant
import com.brandyodhiambo.mufasa.designsystem.components.layout.MufasaDivider
import com.brandyodhiambo.mufasa.designsystem.theme.MufasaTheme
import com.brandyodhiambo.mufasa.designsystem.theme.MufasaThemeMode

@Immutable
data class MufasaSocialLoginOption(
    val id: String,
    val label: String,
    val icon: ImageVector? = null,
)

@Composable
fun MufasaLoginScreen(
    onLoginClick: (MufasaLoginCredentials) -> Unit,
    modifier: Modifier = Modifier,
    state: MufasaLoginFormState = rememberMufasaLoginFormState(),
    identifierType: MufasaLoginIdentifierType = MufasaLoginIdentifierType.Email,
    isLoading: Boolean = false,
    errorMessage: String? = null,
    onDismissError: (() -> Unit)? = null,
    logo: @Composable (() -> Unit)? = null,
    onForgotPasswordClick: (() -> Unit)? = null,
    onSignUpClick: (() -> Unit)? = null,
    onBiometricLoginClick: (() -> Unit)? = null,
    socialLoginOptions: List<MufasaSocialLoginOption> = emptyList(),
    onSocialLoginClick: (MufasaSocialLoginOption) -> Unit = {},
    showRememberMe: Boolean = true,
    strings: MufasaLoginStrings = MufasaLoginStrings(),
    identifierValidator: MufasaFieldValidator = identifierType.defaultValidator(strings),
    passwordValidator: MufasaFieldValidator = MufasaValidators.required(strings.passwordRequiredError),
) {
    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(
            modifier =
                Modifier
                    .fillMaxSize()
                    .safeDrawingPadding()
                    .verticalScroll(rememberScrollState()),
            contentAlignment = Alignment.TopCenter,
        ) {
            Column(
                modifier =
                    Modifier
                        .widthIn(max = 480.dp)
                        .fillMaxWidth()
                        .padding(horizontal = MufasaTheme.spacing.extraLarge, vertical = MufasaTheme.spacing.huge),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                LoginHeader(logo = logo, title = strings.title, subtitle = strings.subtitle)
                Spacer(Modifier.height(MufasaTheme.spacing.huge))

                MufasaLoginForm(
                    onLoginClick = onLoginClick,
                    state = state,
                    identifierType = identifierType,
                    isLoading = isLoading,
                    errorMessage = errorMessage,
                    onDismissError = onDismissError,
                    onForgotPasswordClick = onForgotPasswordClick,
                    showRememberMe = showRememberMe,
                    strings = strings,
                    identifierValidator = identifierValidator,
                    passwordValidator = passwordValidator,
                )

                if (onBiometricLoginClick != null) {
                    Spacer(Modifier.height(MufasaTheme.spacing.medium))
                    MufasaButton(
                        text = strings.biometricLogin,
                        onClick = onBiometricLoginClick,
                        variant = MufasaButtonVariant.Outlined,
                        leadingIcon = Icons.Outlined.Fingerprint,
                        enabled = !isLoading,
                        fillMaxWidth = true,
                    )
                }

                if (socialLoginOptions.isNotEmpty()) {
                    Spacer(Modifier.height(MufasaTheme.spacing.extraLarge))
                    LabeledDivider(text = strings.socialDivider)
                    Spacer(Modifier.height(MufasaTheme.spacing.large))
                    Column(verticalArrangement = Arrangement.spacedBy(MufasaTheme.spacing.medium)) {
                        socialLoginOptions.forEach { option ->
                            MufasaButton(
                                text = option.label,
                                onClick = { onSocialLoginClick(option) },
                                variant = MufasaButtonVariant.Outlined,
                                leadingIcon = option.icon,
                                enabled = !isLoading,
                                fillMaxWidth = true,
                            )
                        }
                    }
                }

                if (onSignUpClick != null) {
                    Spacer(Modifier.height(MufasaTheme.spacing.extraLarge))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            strings.noAccountPrompt,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        TextButton(onClick = onSignUpClick, enabled = !isLoading) { Text(strings.signUp) }
                    }
                }
            }
        }
    }
}

@Composable
private fun LoginHeader(
    logo: @Composable (() -> Unit)?,
    title: String,
    subtitle: String,
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        if (logo != null) {
            logo()
            Spacer(Modifier.height(MufasaTheme.spacing.extraLarge))
        }
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
            modifier = Modifier.semantics { heading() },
        )
        Spacer(Modifier.height(MufasaTheme.spacing.small))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun LabeledDivider(text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        MufasaDivider(modifier = Modifier.weight(1f))
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 12.dp),
        )
        MufasaDivider(modifier = Modifier.weight(1f))
    }
}

@Preview(name = "Login – light", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun MufasaLoginScreenLightPreview() {
    MufasaTheme(themeMode = MufasaThemeMode.Light) {
        MufasaLoginScreen(
            onLoginClick = {},
            onForgotPasswordClick = {},
            onSignUpClick = {},
            onBiometricLoginClick = {},
            socialLoginOptions = listOf(MufasaSocialLoginOption(id = "google", label = "Continue with Google")),
        )
    }
}

@Preview(name = "Login – dark, error", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun MufasaLoginScreenDarkPreview() {
    MufasaTheme(themeMode = MufasaThemeMode.Dark) {
        MufasaLoginScreen(
            onLoginClick = {},
            errorMessage = "Wrong email or password. Try again.",
            identifierType = MufasaLoginIdentifierType.PhoneNumber,
            onSignUpClick = {},
        )
    }
}
