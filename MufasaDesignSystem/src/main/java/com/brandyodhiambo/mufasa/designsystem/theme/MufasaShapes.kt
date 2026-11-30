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

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

object MufasaCornerRadius {
    val extraSmall = 4.dp
    val small = 8.dp
    val medium = 12.dp
    val large = 16.dp
    val extraLarge = 28.dp
}

val MufasaShapes: Shapes =
    Shapes(
        extraSmall = RoundedCornerShape(MufasaCornerRadius.extraSmall),
        small = RoundedCornerShape(MufasaCornerRadius.small),
        medium = RoundedCornerShape(MufasaCornerRadius.medium),
        large = RoundedCornerShape(MufasaCornerRadius.large),
        extraLarge = RoundedCornerShape(MufasaCornerRadius.extraLarge),
    )
