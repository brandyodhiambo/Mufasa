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

fun interface MufasaFieldValidator {
    fun validate(value: String): String?
}

object MufasaValidators {
    private val EmailPattern = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    private val PhoneNumberPattern = Regex("^\\+?[0-9]{9,15}$")

    fun required(errorMessage: String = "This field is required"): MufasaFieldValidator =
        MufasaFieldValidator { value -> if (value.isBlank()) errorMessage else null }

    fun email(errorMessage: String = "Enter a valid email address"): MufasaFieldValidator =
        MufasaFieldValidator { value -> if (EmailPattern.matches(value.trim())) null else errorMessage }

    fun phoneNumber(errorMessage: String = "Enter a valid phone number"): MufasaFieldValidator =
        MufasaFieldValidator { value ->
            val normalized = value.replace(" ", "").replace("-", "")
            if (PhoneNumberPattern.matches(normalized)) null else errorMessage
        }

    fun minLength(
        length: Int,
        errorMessage: String = "Must be at least $length characters",
    ): MufasaFieldValidator = MufasaFieldValidator { value -> if (value.length < length) errorMessage else null }

    fun allOf(vararg validators: MufasaFieldValidator): MufasaFieldValidator =
        MufasaFieldValidator { value -> validators.firstNotNullOfOrNull { it.validate(value) } }
}
