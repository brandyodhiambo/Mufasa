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

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

object MufasaColorPalette {
    val Green50 = Color(0xFFF3F9E9)
    val Green100 = Color(0xFFE1F0C8)
    val Green200 = Color(0xFFC6E39A)
    val Green300 = Color(0xFFA6D262)
    val Green500 = Color(0xFF80BA27)
    val Green700 = Color(0xFF4C7A12)
    val Green900 = Color(0xFF1F3A05)

    val Brown100 = Color(0xFFF1E6D8)
    val Brown200 = Color(0xFFDCC7AC)
    val Brown700 = Color(0xFF4D3B24)
    val Brown800 = Color(0xFF3A2C1A)
    val Brown900 = Color(0xFF2A1F12)

    val Gold100 = Color(0xFFFDF2CF)
    val Gold300 = Color(0xFFE9C45A)
    val Gold700 = Color(0xFF7A5B00)
    val Gold900 = Color(0xFF3D2E00)

    val White = Color(0xFFFFFFFF)
    val Neutral50 = Color(0xFFFEFEFF)
    val Neutral100 = Color(0xFFF5F4F4)
    val Neutral200 = Color(0xFFE6E4E3)
    val Neutral300 = Color(0xFFCAC7C5)
    val Neutral500 = Color(0xFF79756F)
    val Neutral600 = Color(0xFF55524D)
    val Neutral700 = Color(0xFF454443)
    val Neutral800 = Color(0xFF393938)
    val Neutral850 = Color(0xFF2C2C2C)
    val Neutral900 = Color(0xFF1C1B1A)
    val Black = Color(0xFF000000)

    val Red100 = Color(0xFFF9DEDC)
    val Red300 = Color(0xFFFF8989)
    val Red700 = Color(0xFFB3261E)
    val Red900 = Color(0xFF410E0B)

    val SuccessGreen100 = Color(0xFFD5F5DF)
    val SuccessGreen300 = Color(0xFF59D97D)
    val SuccessGreen700 = Color(0xFF205A41)
    val SuccessGreen900 = Color(0xFF0B2419)

    val Amber100 = Color(0xFFFFEFC7)
    val Amber300 = Color(0xFFF5C451)
    val Amber700 = Color(0xFF8A5A00)
    val Amber900 = Color(0xFF2E1D00)

    val Blue100 = Color(0xFFD8E6FC)
    val Blue300 = Color(0xFF8AB4F8)
    val Blue700 = Color(0xFF1E5BB8)
    val Blue900 = Color(0xFF0A2347)
}

val MufasaLightColorScheme: ColorScheme =
    lightColorScheme(
        primary = MufasaColorPalette.Green700,
        onPrimary = MufasaColorPalette.White,
        primaryContainer = MufasaColorPalette.Green100,
        onPrimaryContainer = MufasaColorPalette.Green900,
        secondary = MufasaColorPalette.Brown700,
        onSecondary = MufasaColorPalette.White,
        secondaryContainer = MufasaColorPalette.Brown100,
        onSecondaryContainer = MufasaColorPalette.Brown900,
        tertiary = MufasaColorPalette.Gold700,
        onTertiary = MufasaColorPalette.White,
        tertiaryContainer = MufasaColorPalette.Gold100,
        onTertiaryContainer = MufasaColorPalette.Gold900,
        background = MufasaColorPalette.Neutral50,
        onBackground = MufasaColorPalette.Neutral900,
        surface = MufasaColorPalette.Neutral50,
        onSurface = MufasaColorPalette.Neutral900,
        surfaceVariant = MufasaColorPalette.Neutral100,
        onSurfaceVariant = MufasaColorPalette.Neutral600,
        surfaceContainerLowest = MufasaColorPalette.White,
        surfaceContainerLow = MufasaColorPalette.Neutral50,
        surfaceContainer = MufasaColorPalette.Neutral100,
        surfaceContainerHigh = MufasaColorPalette.Neutral100,
        surfaceContainerHighest = MufasaColorPalette.Neutral200,
        outline = MufasaColorPalette.Neutral500,
        outlineVariant = MufasaColorPalette.Neutral300,
        error = MufasaColorPalette.Red700,
        onError = MufasaColorPalette.White,
        errorContainer = MufasaColorPalette.Red100,
        onErrorContainer = MufasaColorPalette.Red900,
    )

val MufasaDarkColorScheme: ColorScheme =
    darkColorScheme(
        primary = MufasaColorPalette.Green300,
        onPrimary = MufasaColorPalette.Green900,
        primaryContainer = MufasaColorPalette.Green700,
        onPrimaryContainer = MufasaColorPalette.Green100,
        secondary = MufasaColorPalette.Brown200,
        onSecondary = MufasaColorPalette.Brown900,
        secondaryContainer = MufasaColorPalette.Brown800,
        onSecondaryContainer = MufasaColorPalette.Brown100,
        tertiary = MufasaColorPalette.Gold300,
        onTertiary = MufasaColorPalette.Gold900,
        tertiaryContainer = MufasaColorPalette.Gold700,
        onTertiaryContainer = MufasaColorPalette.Gold100,
        background = MufasaColorPalette.Neutral900,
        onBackground = MufasaColorPalette.Neutral100,
        surface = MufasaColorPalette.Neutral900,
        onSurface = MufasaColorPalette.Neutral100,
        surfaceVariant = MufasaColorPalette.Neutral800,
        onSurfaceVariant = MufasaColorPalette.Neutral300,
        surfaceContainerLowest = MufasaColorPalette.Black,
        surfaceContainerLow = MufasaColorPalette.Neutral900,
        surfaceContainer = MufasaColorPalette.Neutral850,
        surfaceContainerHigh = MufasaColorPalette.Neutral800,
        surfaceContainerHighest = MufasaColorPalette.Neutral700,
        outline = MufasaColorPalette.Neutral500,
        outlineVariant = MufasaColorPalette.Neutral700,
        error = MufasaColorPalette.Red300,
        onError = MufasaColorPalette.Red900,
        errorContainer = MufasaColorPalette.Red700,
        onErrorContainer = MufasaColorPalette.Red100,
    )

@Immutable
data class MufasaExtendedColors(
    val success: Color,
    val onSuccess: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,
    val warning: Color,
    val onWarning: Color,
    val warningContainer: Color,
    val onWarningContainer: Color,
    val info: Color,
    val onInfo: Color,
    val infoContainer: Color,
    val onInfoContainer: Color,
)

val MufasaLightExtendedColors =
    MufasaExtendedColors(
        success = MufasaColorPalette.SuccessGreen700,
        onSuccess = MufasaColorPalette.White,
        successContainer = MufasaColorPalette.SuccessGreen100,
        onSuccessContainer = MufasaColorPalette.SuccessGreen900,
        warning = MufasaColorPalette.Amber700,
        onWarning = MufasaColorPalette.White,
        warningContainer = MufasaColorPalette.Amber100,
        onWarningContainer = MufasaColorPalette.Amber900,
        info = MufasaColorPalette.Blue700,
        onInfo = MufasaColorPalette.White,
        infoContainer = MufasaColorPalette.Blue100,
        onInfoContainer = MufasaColorPalette.Blue900,
    )

val MufasaDarkExtendedColors =
    MufasaExtendedColors(
        success = MufasaColorPalette.SuccessGreen300,
        onSuccess = MufasaColorPalette.SuccessGreen900,
        successContainer = MufasaColorPalette.SuccessGreen700,
        onSuccessContainer = MufasaColorPalette.SuccessGreen100,
        warning = MufasaColorPalette.Amber300,
        onWarning = MufasaColorPalette.Amber900,
        warningContainer = MufasaColorPalette.Amber700,
        onWarningContainer = MufasaColorPalette.Amber100,
        info = MufasaColorPalette.Blue300,
        onInfo = MufasaColorPalette.Blue900,
        infoContainer = MufasaColorPalette.Blue700,
        onInfoContainer = MufasaColorPalette.Blue100,
    )

internal val LocalMufasaExtendedColors = staticCompositionLocalOf { MufasaLightExtendedColors }
