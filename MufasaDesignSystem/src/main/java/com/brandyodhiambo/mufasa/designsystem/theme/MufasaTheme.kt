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
package com.brandyodhiambo.mufasa.designsystem.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.platform.LocalContext

enum class MufasaThemeMode {
    Light,
    Dark,
    System,
}

@Composable
fun MufasaTheme(
    themeMode: MufasaThemeMode = MufasaThemeMode.System,
    useDynamicColor: Boolean = false,
    lightColorScheme: ColorScheme = MufasaLightColorScheme,
    darkColorScheme: ColorScheme = MufasaDarkColorScheme,
    lightExtendedColors: MufasaExtendedColors = MufasaLightExtendedColors,
    darkExtendedColors: MufasaExtendedColors = MufasaDarkExtendedColors,
    typography: Typography = MufasaTypography,
    shapes: Shapes = MufasaShapes,
    spacing: MufasaSpacing = MufasaSpacing(),
    content: @Composable () -> Unit,
) {
    val isDarkTheme =
        when (themeMode) {
            MufasaThemeMode.Light -> false
            MufasaThemeMode.Dark -> true
            MufasaThemeMode.System -> isSystemInDarkTheme()
        }

    val colorScheme =
        when {
            useDynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
                val context = LocalContext.current
                if (isDarkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
            }

            isDarkTheme -> {
                darkColorScheme
            }

            else -> {
                lightColorScheme
            }
        }

    CompositionLocalProvider(
        LocalMufasaExtendedColors provides if (isDarkTheme) darkExtendedColors else lightExtendedColors,
        LocalMufasaSpacing provides spacing,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            shapes = shapes,
            content = content,
        )
    }
}

object MufasaTheme {
    val colorScheme: ColorScheme
        @Composable
        @ReadOnlyComposable
        get() = MaterialTheme.colorScheme

    val extendedColors: MufasaExtendedColors
        @Composable
        @ReadOnlyComposable
        get() = LocalMufasaExtendedColors.current

    val typography: Typography
        @Composable
        @ReadOnlyComposable
        get() = MaterialTheme.typography

    val shapes: Shapes
        @Composable
        @ReadOnlyComposable
        get() = MaterialTheme.shapes

    val spacing: MufasaSpacing
        @Composable
        @ReadOnlyComposable
        get() = LocalMufasaSpacing.current
}
