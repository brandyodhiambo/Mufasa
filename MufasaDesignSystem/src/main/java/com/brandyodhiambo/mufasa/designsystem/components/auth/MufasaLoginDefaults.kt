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

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.saveable.rememberSaveable

@Composable
fun rememberMufasaLoginFormState(
    initialIdentifier: String = "",
    initialRememberMe: Boolean = false,
): MufasaLoginFormState =
    rememberSaveable(saver = MufasaLoginFormState.Saver) {
        MufasaLoginFormState(initialIdentifier = initialIdentifier, initialRememberMe = initialRememberMe)
    }

@Immutable
data class MufasaLoginStrings(
    val title: String = "Welcome back",
    val subtitle: String = "Sign in to continue",
    val emailLabel: String = "Email",
    val usernameLabel: String = "Username",
    val phoneNumberLabel: String = "Phone number",
    val passwordLabel: String = "Password",
    val forgotPassword: String = "Forgot password?",
    val rememberMe: String = "Remember me",
    val loginButton: String = "Sign in",
    val loginButtonLoading: String = "Signing in…",
    val socialDivider: String = "or continue with",
    val biometricLogin: String = "Sign in with biometrics",
    val noAccountPrompt: String = "Don't have an account?",
    val signUp: String = "Sign up",
    val identifierRequiredError: String = "This field is required",
    val invalidEmailError: String = "Enter a valid email address",
    val invalidPhoneNumberError: String = "Enter a valid phone number",
    val passwordRequiredError: String = "Enter your password",
) {
    fun identifierLabel(type: MufasaLoginIdentifierType): String =
        when (type) {
            MufasaLoginIdentifierType.Email -> emailLabel
            MufasaLoginIdentifierType.Username -> usernameLabel
            MufasaLoginIdentifierType.PhoneNumber -> phoneNumberLabel
        }
}
