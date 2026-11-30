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
package com.brandyodhiambo.mufasa.designsystem.components.layout

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class MufasaCardVariant {
    Filled,
    Elevated,
    Outlined,
}

@Composable
fun MufasaCard(
    modifier: Modifier = Modifier,
    variant: MufasaCardVariant = MufasaCardVariant.Filled,
    onClick: (() -> Unit)? = null,
    shape: Shape = MaterialTheme.shapes.large,
    contentPadding: Dp = 16.dp,
    content: @Composable ColumnScope.() -> Unit,
) {
    val paddedContent: @Composable ColumnScope.() -> Unit = {
        Column(modifier = Modifier.padding(contentPadding), content = content)
    }
    when (variant) {
        MufasaCardVariant.Filled -> {
            val colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHighest)
            if (onClick != null) {
                Card(onClick = onClick, modifier = modifier, shape = shape, colors = colors, content = paddedContent)
            } else {
                Card(modifier = modifier, shape = shape, colors = colors, content = paddedContent)
            }
        }

        MufasaCardVariant.Elevated -> {
            if (onClick != null) {
                ElevatedCard(onClick = onClick, modifier = modifier, shape = shape, content = paddedContent)
            } else {
                ElevatedCard(modifier = modifier, shape = shape, content = paddedContent)
            }
        }

        MufasaCardVariant.Outlined -> {
            if (onClick != null) {
                OutlinedCard(onClick = onClick, modifier = modifier, shape = shape, content = paddedContent)
            } else {
                OutlinedCard(modifier = modifier, shape = shape, content = paddedContent)
            }
        }
    }
}
