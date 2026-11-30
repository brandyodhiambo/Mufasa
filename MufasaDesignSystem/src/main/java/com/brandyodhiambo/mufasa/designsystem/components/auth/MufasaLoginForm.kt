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
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.brandyodhiambo.mufasa.designsystem.components.button.MufasaButton
import com.brandyodhiambo.mufasa.designsystem.components.feedback.MufasaBanner
import com.brandyodhiambo.mufasa.designsystem.components.feedback.MufasaStatus
import com.brandyodhiambo.mufasa.designsystem.components.input.MufasaPasswordTextField
import com.brandyodhiambo.mufasa.designsystem.components.input.MufasaTextField
import com.brandyodhiambo.mufasa.designsystem.components.selection.MufasaCheckbox

@Composable
fun MufasaLoginForm(
    onLoginClick: (MufasaLoginCredentials) -> Unit,
    modifier: Modifier = Modifier,
    state: MufasaLoginFormState = rememberMufasaLoginFormState(),
    identifierType: MufasaLoginIdentifierType = MufasaLoginIdentifierType.Email,
    isLoading: Boolean = false,
    errorMessage: String? = null,
    onDismissError: (() -> Unit)? = null,
    onForgotPasswordClick: (() -> Unit)? = null,
    showRememberMe: Boolean = true,
    strings: MufasaLoginStrings = MufasaLoginStrings(),
    identifierValidator: MufasaFieldValidator = identifierType.defaultValidator(strings),
    passwordValidator: MufasaFieldValidator = MufasaValidators.required(strings.passwordRequiredError),
) {
    val focusManager = LocalFocusManager.current
    val passwordFocusRequester = remember { FocusRequester() }

    val submit: () -> Unit = {
        if (!isLoading && state.validate(identifierValidator, passwordValidator)) {
            focusManager.clearFocus()
            onLoginClick(state.toCredentials())
        }
    }

    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        if (errorMessage != null) {
            MufasaBanner(message = errorMessage, status = MufasaStatus.Error, onDismiss = onDismissError)
            Spacer(Modifier.height(12.dp))
        }

        MufasaTextField(
            value = state.identifier,
            onValueChange = state::onIdentifierChange,
            label = strings.identifierLabel(identifierType),
            leadingIcon = identifierType.icon,
            errorMessage = state.identifierError,
            enabled = !isLoading,
            keyboardOptions =
                KeyboardOptions(
                    keyboardType = identifierType.keyboardType,
                    imeAction = ImeAction.Next,
                    autoCorrectEnabled = false,
                ),
            keyboardActions = KeyboardActions(onNext = { passwordFocusRequester.requestFocus() }),
            autofillContentType = identifierType.autofillContentType,
        )

        MufasaPasswordTextField(
            value = state.password,
            onValueChange = state::onPasswordChange,
            modifier = Modifier.focusRequester(passwordFocusRequester),
            label = strings.passwordLabel,
            errorMessage = state.passwordError,
            enabled = !isLoading,
            imeAction = ImeAction.Done,
            keyboardActions = KeyboardActions(onDone = { submit() }),
        )

        if (showRememberMe || onForgotPasswordClick != null) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                if (showRememberMe) {
                    MufasaCheckbox(
                        checked = state.rememberMe,
                        onCheckedChange = { state.rememberMe = it },
                        label = strings.rememberMe,
                        enabled = !isLoading,
                    )
                }
                Spacer(Modifier.weight(1f))
                if (onForgotPasswordClick != null) {
                    TextButton(onClick = onForgotPasswordClick, enabled = !isLoading) {
                        Text(strings.forgotPassword)
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))
        MufasaButton(
            text = strings.loginButton,
            onClick = submit,
            isLoading = isLoading,
            loadingText = strings.loginButtonLoading,
            fillMaxWidth = true,
        )
    }
}
