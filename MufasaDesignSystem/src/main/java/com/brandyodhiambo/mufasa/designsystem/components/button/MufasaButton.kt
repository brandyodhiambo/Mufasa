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
package com.brandyodhiambo.mufasa.designsystem.components.button

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.brandyodhiambo.mufasa.designsystem.theme.MufasaTheme

enum class MufasaButtonVariant {
    Primary,
    Secondary,
    Tonal,
    Outlined,
    Text,
    Destructive,
}

enum class MufasaButtonSize(
    val minHeight: Dp,
    val horizontalPadding: Dp,
    val iconSize: Dp,
) {
    Small(minHeight = 36.dp, horizontalPadding = 12.dp, iconSize = 16.dp),
    Medium(minHeight = 44.dp, horizontalPadding = 20.dp, iconSize = 18.dp),
    Large(minHeight = 56.dp, horizontalPadding = 24.dp, iconSize = 20.dp),
}

object MufasaButtonDefaults {
    val shape: Shape
        @Composable get() = MaterialTheme.shapes.medium

    @Composable
    fun colors(variant: MufasaButtonVariant): ButtonColors {
        val colors = MaterialTheme.colorScheme
        val disabledContainer = colors.onSurface.copy(alpha = 0.12f)
        val disabledContent = colors.onSurface.copy(alpha = 0.38f)
        return when (variant) {
            MufasaButtonVariant.Primary -> {
                ButtonDefaults.buttonColors(colors.primary, colors.onPrimary, disabledContainer, disabledContent)
            }

            MufasaButtonVariant.Secondary -> {
                ButtonDefaults.buttonColors(colors.secondary, colors.onSecondary, disabledContainer, disabledContent)
            }

            MufasaButtonVariant.Tonal -> {
                ButtonDefaults.buttonColors(
                    colors.secondaryContainer,
                    colors.onSecondaryContainer,
                    disabledContainer,
                    disabledContent,
                )
            }

            MufasaButtonVariant.Outlined, MufasaButtonVariant.Text -> {
                ButtonDefaults.buttonColors(Color.Transparent, colors.primary, Color.Transparent, disabledContent)
            }

            MufasaButtonVariant.Destructive -> {
                ButtonDefaults.buttonColors(colors.error, colors.onError, disabledContainer, disabledContent)
            }
        }
    }

    @Composable
    fun border(
        variant: MufasaButtonVariant,
        enabled: Boolean,
    ): BorderStroke? =
        if (variant == MufasaButtonVariant.Outlined) {
            BorderStroke(
                width = 1.dp,
                color =
                    if (enabled) {
                        MaterialTheme.colorScheme.outline
                    } else {
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)
                    },
            )
        } else {
            null
        }
}

@Composable
fun MufasaButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: MufasaButtonVariant = MufasaButtonVariant.Primary,
    size: MufasaButtonSize = MufasaButtonSize.Large,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    loadingText: String? = null,
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = null,
    fillMaxWidth: Boolean = false,
    shape: Shape = MufasaButtonDefaults.shape,
    colors: ButtonColors = MufasaButtonDefaults.colors(variant),
) {
    MufasaButton(
        onClick = onClick,
        modifier = modifier.semantics { if (isLoading) stateDescription = "Loading" },
        variant = variant,
        size = size,
        enabled = enabled,
        isLoading = isLoading,
        fillMaxWidth = fillMaxWidth,
        shape = shape,
        colors = colors,
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(size.iconSize),
                color = LocalContentColor.current,
                strokeWidth = 2.dp,
            )
            Spacer(Modifier.width(8.dp))
            Text(text = loadingText ?: text, maxLines = 1, overflow = TextOverflow.Ellipsis)
        } else {
            if (leadingIcon != null) {
                Icon(leadingIcon, contentDescription = null, modifier = Modifier.size(size.iconSize))
                Spacer(Modifier.width(8.dp))
            }
            Text(text = text, maxLines = 1, overflow = TextOverflow.Ellipsis)
            if (trailingIcon != null) {
                Spacer(Modifier.width(8.dp))
                Icon(trailingIcon, contentDescription = null, modifier = Modifier.size(size.iconSize))
            }
        }
    }
}

@Composable
fun MufasaButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: MufasaButtonVariant = MufasaButtonVariant.Primary,
    size: MufasaButtonSize = MufasaButtonSize.Large,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    fillMaxWidth: Boolean = false,
    shape: Shape = MufasaButtonDefaults.shape,
    colors: ButtonColors = MufasaButtonDefaults.colors(variant),
    contentPadding: PaddingValues = PaddingValues(horizontal = size.horizontalPadding),
    content: @Composable RowScope.() -> Unit,
) {
    Button(
        onClick = { if (!isLoading) onClick() },
        modifier =
            modifier
                .then(if (fillMaxWidth) Modifier.fillMaxWidth() else Modifier)
                .defaultMinSize(minHeight = size.minHeight),
        enabled = enabled,
        shape = shape,
        colors = colors,
        elevation = null,
        border = MufasaButtonDefaults.border(variant, enabled),
        contentPadding = contentPadding,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            content = content,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MufasaButtonPreview() {
    MufasaTheme {
        androidx.compose.foundation.layout.Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.width(320.dp),
        ) {
            MufasaButtonVariant.entries.forEach { variant ->
                MufasaButton(text = variant.name, onClick = {}, variant = variant, fillMaxWidth = true)
            }
            MufasaButton(
                text = "With icons",
                onClick = {},
                leadingIcon = Icons.Default.Add,
                trailingIcon = Icons.AutoMirrored.Filled.ArrowForward,
            )
            MufasaButton(text = "Sign in", onClick = {}, isLoading = true, loadingText = "Signing in…", fillMaxWidth = true)
        }
    }
}
