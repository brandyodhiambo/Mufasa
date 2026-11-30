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

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MufasaValidatorsTest {
    @Test
    fun `email validator accepts a valid address and rejects an invalid one`() {
        val validator = MufasaValidators.email("bad")
        assertNull(validator.validate("brandy@example.com"))
        assertEquals("bad", validator.validate("brandy@"))
    }

    @Test
    fun `phone number validator ignores spaces and dashes`() {
        val validator = MufasaValidators.phoneNumber()
        assertNull(validator.validate("+254 712-345-678"))
        assertTrue(validator.validate("12ab") != null)
    }

    @Test
    fun `allOf returns the first error`() {
        val validator = MufasaValidators.allOf(MufasaValidators.required("required"), MufasaValidators.minLength(8, "short"))
        assertEquals("required", validator.validate(" "))
        assertEquals("short", validator.validate("abc"))
        assertNull(validator.validate("abcdefgh"))
    }

    @Test
    fun `login form state validates and clears errors on edit`() {
        val state = MufasaLoginFormState()
        val strings = MufasaLoginStrings()
        val isValid =
            state.validate(
                MufasaLoginIdentifierType.Email.defaultValidator(strings),
                MufasaValidators.required(strings.passwordRequiredError),
            )
        assertFalse(isValid)
        assertEquals(strings.identifierRequiredError, state.identifierError)
        assertEquals(strings.passwordRequiredError, state.passwordError)

        state.onIdentifierChange("  brandy@example.com ")
        state.onPasswordChange("secret")
        assertNull(state.identifierError)
        assertNull(state.passwordError)
        assertEquals("brandy@example.com", state.toCredentials().identifier)
    }
}
