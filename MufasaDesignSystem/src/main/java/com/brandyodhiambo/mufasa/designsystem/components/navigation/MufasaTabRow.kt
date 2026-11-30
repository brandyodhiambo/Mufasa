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
package com.brandyodhiambo.mufasa.designsystem.components.navigation

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.SecondaryScrollableTabRow
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow

enum class MufasaTabRowStyle {
    Primary,
    Secondary,
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MufasaTabRow(
    tabs: List<String>,
    selectedIndex: Int,
    onTabSelected: (index: Int) -> Unit,
    modifier: Modifier = Modifier,
    style: MufasaTabRowStyle = MufasaTabRowStyle.Primary,
    isScrollable: Boolean = false,
) {
    val tabContent: @Composable () -> Unit = {
        tabs.forEachIndexed { index, title ->
            Tab(
                selected = index == selectedIndex,
                onClick = { onTabSelected(index) },
                text = { Text(title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
            )
        }
    }
    when {
        style == MufasaTabRowStyle.Primary && isScrollable -> {
            PrimaryScrollableTabRow(selectedTabIndex = selectedIndex, modifier = modifier, tabs = tabContent)
        }

        style == MufasaTabRowStyle.Primary -> {
            PrimaryTabRow(selectedTabIndex = selectedIndex, modifier = modifier, tabs = tabContent)
        }

        isScrollable -> {
            SecondaryScrollableTabRow(selectedTabIndex = selectedIndex, modifier = modifier, tabs = tabContent)
        }

        else -> {
            SecondaryTabRow(selectedTabIndex = selectedIndex, modifier = modifier, tabs = tabContent)
        }
    }
}
