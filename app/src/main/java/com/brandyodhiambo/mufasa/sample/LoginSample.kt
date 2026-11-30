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
package com.brandyodhiambo.mufasa.sample

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pets
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.brandyodhiambo.mufasa.designsystem.components.auth.MufasaLoginScreen
import com.brandyodhiambo.mufasa.designsystem.components.auth.MufasaSocialLoginOption
import com.brandyodhiambo.mufasa.designsystem.components.auth.rememberMufasaLoginFormState
import com.brandyodhiambo.mufasa.designsystem.components.display.MufasaIconContainer
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private const val DEMO_PASSWORD = "mufasa123"

@Composable
fun LoginSampleScreen(onSignedIn: (email: String) -> Unit) {
    val coroutineScope = rememberCoroutineScope()
    val loginFormState = rememberMufasaLoginFormState()
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    MufasaLoginScreen(
        state = loginFormState,
        isLoading = isLoading,
        errorMessage = errorMessage,
        onDismissError = { errorMessage = null },
        logo = {
            MufasaIconContainer(
                icon = Icons.Default.Pets,
                contentDescription = null,
                size = 72.dp,
                modifier = Modifier.size(72.dp),
            )
        },
        onLoginClick = { credentials ->
            coroutineScope.launch {
                errorMessage = null
                isLoading = true
                delay(1_500)
                isLoading = false
                if (credentials.password == DEMO_PASSWORD) {
                    onSignedIn(credentials.identifier)
                } else {
                    loginFormState.clearPassword()
                    errorMessage = "Wrong email or password. Hint: the demo password is $DEMO_PASSWORD"
                }
            }
        },
        onForgotPasswordClick = { errorMessage = "Password reset is not part of the demo." },
        onSignUpClick = { errorMessage = "Sign-up is not part of the demo." },
        onBiometricLoginClick = { errorMessage = "Connect androidx.biometric in your app to enable this." },
        socialLoginOptions = listOf(MufasaSocialLoginOption(id = "google", label = "Continue with Google")),
        onSocialLoginClick = { option -> errorMessage = "${option.label} is not wired up in the demo." },
    )
}
