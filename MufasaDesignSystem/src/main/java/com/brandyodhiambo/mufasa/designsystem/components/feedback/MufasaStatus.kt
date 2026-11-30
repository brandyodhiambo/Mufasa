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
package com.brandyodhiambo.mufasa.designsystem.components.feedback

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.brandyodhiambo.mufasa.designsystem.theme.MufasaTheme

enum class MufasaStatus {
    Info,
    Success,
    Warning,
    Error,
}

@Immutable
data class MufasaStatusStyle(
    val containerColor: Color,
    val contentColor: Color,
    val accentColor: Color,
    val icon: ImageVector,
)

@Composable
fun MufasaStatus.style(): MufasaStatusStyle {
    val extended = MufasaTheme.extendedColors
    return when (this) {
        MufasaStatus.Info -> {
            MufasaStatusStyle(extended.infoContainer, extended.onInfoContainer, extended.info, Icons.Outlined.Info)
        }

        MufasaStatus.Success -> {
            MufasaStatusStyle(extended.successContainer, extended.onSuccessContainer, extended.success, Icons.Outlined.CheckCircle)
        }

        MufasaStatus.Warning -> {
            MufasaStatusStyle(extended.warningContainer, extended.onWarningContainer, extended.warning, Icons.Outlined.WarningAmber)
        }

        MufasaStatus.Error -> {
            MufasaStatusStyle(
                MaterialTheme.colorScheme.errorContainer,
                MaterialTheme.colorScheme.onErrorContainer,
                MaterialTheme.colorScheme.error,
                Icons.Outlined.ErrorOutline,
            )
        }
    }
}
