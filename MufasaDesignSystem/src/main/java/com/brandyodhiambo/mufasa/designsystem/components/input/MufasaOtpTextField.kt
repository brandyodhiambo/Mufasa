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
package com.brandyodhiambo.mufasa.designsystem.components.input

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.semantics.contentType
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun MufasaOtpTextField(
    otpValue: String,
    onOtpValueChange: (value: String, isComplete: Boolean) -> Unit,
    modifier: Modifier = Modifier,
    length: Int = 6,
    errorMessage: String? = null,
    enabled: Boolean = true,
    isMasked: Boolean = false,
) {
    require(length > 0) { "OTP length must be greater than 0, was $length" }
    var isFocused by remember { mutableStateOf(false) }
    val isError = errorMessage != null

    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        BasicTextField(
            value = otpValue,
            onValueChange = { newValue ->
                val digitsOnly = newValue.filter(Char::isDigit).take(length)
                if (digitsOnly != otpValue) onOtpValueChange(digitsOnly, digitsOnly.length == length)
            },
            modifier =
                Modifier
                    .onFocusChanged { isFocused = it.isFocused }
                    .semantics { contentType = ContentType.SmsOtpCode },
            enabled = enabled,
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword, imeAction = ImeAction.Done),
            decorationBox = {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    repeat(length) { index ->
                        OtpDigitCell(
                            digit = otpValue.getOrNull(index),
                            isActive = isFocused && index == otpValue.length.coerceAtMost(length - 1),
                            isError = isError,
                            isMasked = isMasked,
                        )
                    }
                }
            },
        )
        if (errorMessage != null) {
            Spacer(Modifier.height(8.dp))
            Text(errorMessage, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
        }
    }
}

@Composable
private fun OtpDigitCell(
    digit: Char?,
    isActive: Boolean,
    isError: Boolean,
    isMasked: Boolean,
) {
    val borderColor =
        when {
            isError -> MaterialTheme.colorScheme.error
            isActive -> MaterialTheme.colorScheme.primary
            else -> MaterialTheme.colorScheme.outline
        }
    Box(
        modifier =
            Modifier
                .size(width = 48.dp, height = 56.dp)
                .border(if (isActive) 2.dp else 1.dp, borderColor, MaterialTheme.shapes.medium),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = digit?.let { if (isMasked) "•" else it.toString() } ?: "",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}
