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

import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector

enum class MufasaIconButtonVariant {
    Standard,
    Filled,
    Tonal,
    Outlined,
}

@Composable
fun MufasaIconButton(
    icon: ImageVector,
    contentDescription: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: MufasaIconButtonVariant = MufasaIconButtonVariant.Standard,
    enabled: Boolean = true,
) {
    val iconContent: @Composable () -> Unit = { Icon(icon, contentDescription = contentDescription) }
    when (variant) {
        MufasaIconButtonVariant.Standard -> {
            IconButton(onClick = onClick, modifier = modifier, enabled = enabled, content = iconContent)
        }

        MufasaIconButtonVariant.Filled -> {
            FilledIconButton(onClick = onClick, modifier = modifier, enabled = enabled, content = iconContent)
        }

        MufasaIconButtonVariant.Tonal -> {
            FilledTonalIconButton(onClick = onClick, modifier = modifier, enabled = enabled, content = iconContent)
        }

        MufasaIconButtonVariant.Outlined -> {
            OutlinedIconButton(onClick = onClick, modifier = modifier, enabled = enabled, content = iconContent)
        }
    }
}
