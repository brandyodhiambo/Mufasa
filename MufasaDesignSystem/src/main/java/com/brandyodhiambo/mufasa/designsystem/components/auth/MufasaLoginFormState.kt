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

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.setValue
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType

enum class MufasaLoginIdentifierType(
    val keyboardType: KeyboardType,
    val icon: ImageVector,
) {
    Email(KeyboardType.Email, Icons.Outlined.Email),
    Username(KeyboardType.Text, Icons.Outlined.Person),
    PhoneNumber(KeyboardType.Phone, Icons.Outlined.Phone),
    ;

    internal val autofillContentType: ContentType
        get() =
            when (this) {
                Email -> ContentType.EmailAddress
                Username -> ContentType.Username
                PhoneNumber -> ContentType.PhoneNumber
            }

    fun defaultValidator(strings: MufasaLoginStrings): MufasaFieldValidator =
        when (this) {
            Email -> {
                MufasaValidators.allOf(
                    MufasaValidators.required(strings.identifierRequiredError),
                    MufasaValidators.email(strings.invalidEmailError),
                )
            }

            Username -> {
                MufasaValidators.required(strings.identifierRequiredError)
            }

            PhoneNumber -> {
                MufasaValidators.allOf(
                    MufasaValidators.required(strings.identifierRequiredError),
                    MufasaValidators.phoneNumber(strings.invalidPhoneNumberError),
                )
            }
        }
}

@Immutable
data class MufasaLoginCredentials(
    val identifier: String,
    val password: String,
    val rememberMe: Boolean,
)

@Stable
class MufasaLoginFormState(
    initialIdentifier: String = "",
    initialRememberMe: Boolean = false,
) {
    var identifier: String by mutableStateOf(initialIdentifier)
    var password: String by mutableStateOf("")
    var rememberMe: Boolean by mutableStateOf(initialRememberMe)

    var identifierError: String? by mutableStateOf(null)
        private set
    var passwordError: String? by mutableStateOf(null)
        private set

    fun onIdentifierChange(value: String) {
        identifier = value
        identifierError = null
    }

    fun onPasswordChange(value: String) {
        password = value
        passwordError = null
    }

    fun validate(
        identifierValidator: MufasaFieldValidator,
        passwordValidator: MufasaFieldValidator,
    ): Boolean {
        identifierError = identifierValidator.validate(identifier)
        passwordError = passwordValidator.validate(password)
        return identifierError == null && passwordError == null
    }

    fun toCredentials(): MufasaLoginCredentials = MufasaLoginCredentials(identifier.trim(), password, rememberMe)

    fun clearPassword() {
        password = ""
    }

    companion object {
        val Saver: Saver<MufasaLoginFormState, Any> =
            listSaver(
                save = { listOf(it.identifier, it.rememberMe) },
                restore = { MufasaLoginFormState(initialIdentifier = it[0] as String, initialRememberMe = it[1] as Boolean) },
            )
    }
}
