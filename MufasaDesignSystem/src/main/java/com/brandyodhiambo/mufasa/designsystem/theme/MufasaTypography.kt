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

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.brandyodhiambo.mufasa.designsystem.R

val NunitoSansFontFamily: FontFamily =
    FontFamily(
        Font(R.font.nunitosans_extra_light, FontWeight.ExtraLight),
        Font(R.font.nunitosans_light, FontWeight.Light),
        Font(R.font.nunitosans_regular, FontWeight.Normal),
        Font(R.font.nunitosans_medium, FontWeight.Medium),
        Font(R.font.nunitosans_semi_bold, FontWeight.SemiBold),
        Font(R.font.nunitosansbold, FontWeight.Bold),
        Font(R.font.nunitosans_extra_bold, FontWeight.ExtraBold),
        Font(R.font.nunitosansblack, FontWeight.Black),
    )

private fun mufasaTextStyle(
    fontWeight: FontWeight,
    fontSizeSp: Int,
    lineHeightSp: Int,
    letterSpacingSp: Double = 0.0,
) = TextStyle(
    fontFamily = NunitoSansFontFamily,
    fontWeight = fontWeight,
    fontSize = fontSizeSp.sp,
    lineHeight = lineHeightSp.sp,
    letterSpacing = letterSpacingSp.sp,
)

val MufasaTypography: Typography =
    Typography(
        displayLarge = mufasaTextStyle(FontWeight.Normal, 57, 64, -0.25),
        displayMedium = mufasaTextStyle(FontWeight.Normal, 45, 52),
        displaySmall = mufasaTextStyle(FontWeight.Normal, 36, 44),
        headlineLarge = mufasaTextStyle(FontWeight.ExtraBold, 32, 40),
        headlineMedium = mufasaTextStyle(FontWeight.ExtraBold, 28, 36),
        headlineSmall = mufasaTextStyle(FontWeight.ExtraBold, 24, 32),
        titleLarge = mufasaTextStyle(FontWeight.Bold, 22, 28),
        titleMedium = mufasaTextStyle(FontWeight.Bold, 16, 24, 0.15),
        titleSmall = mufasaTextStyle(FontWeight.Bold, 14, 20, 0.1),
        bodyLarge = mufasaTextStyle(FontWeight.Normal, 16, 24, 0.5),
        bodyMedium = mufasaTextStyle(FontWeight.Normal, 14, 20, 0.25),
        bodySmall = mufasaTextStyle(FontWeight.Normal, 12, 16, 0.4),
        labelLarge = mufasaTextStyle(FontWeight.SemiBold, 14, 20, 0.1),
        labelMedium = mufasaTextStyle(FontWeight.SemiBold, 12, 16, 0.5),
        labelSmall = mufasaTextStyle(FontWeight.Medium, 11, 16, 0.5),
    )
