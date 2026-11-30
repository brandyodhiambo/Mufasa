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

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerState
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.PermanentDrawerSheet
import androidx.compose.material3.PermanentNavigationDrawer
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MufasaBottomNavigationBar(
    items: List<MufasaNavigationItem>,
    selectedIndex: Int,
    onItemSelected: (index: Int) -> Unit,
    modifier: Modifier = Modifier,
    alwaysShowLabels: Boolean = true,
) {
    NavigationBar(modifier = modifier) {
        items.forEachIndexed { index, item ->
            val isSelected = index == selectedIndex
            NavigationBarItem(
                selected = isSelected,
                onClick = { onItemSelected(index) },
                icon = { item.IconWithBadge(isSelected) },
                label = { Text(item.label) },
                alwaysShowLabel = alwaysShowLabels,
            )
        }
    }
}

@Composable
fun MufasaNavigationRail(
    items: List<MufasaNavigationItem>,
    selectedIndex: Int,
    onItemSelected: (index: Int) -> Unit,
    modifier: Modifier = Modifier,
    header: @Composable (ColumnScope.() -> Unit)? = null,
) {
    NavigationRail(modifier = modifier, header = header) {
        items.forEachIndexed { index, item ->
            val isSelected = index == selectedIndex
            NavigationRailItem(
                selected = isSelected,
                onClick = { onItemSelected(index) },
                icon = { item.IconWithBadge(isSelected) },
                label = { Text(item.label) },
            )
        }
    }
}

@Composable
fun MufasaModalNavigationDrawer(
    drawerState: DrawerState,
    items: List<MufasaNavigationItem>,
    selectedIndex: Int,
    onItemSelected: (index: Int) -> Unit,
    modifier: Modifier = Modifier,
    header: @Composable (ColumnScope.() -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    ModalNavigationDrawer(
        drawerState = drawerState,
        modifier = modifier,
        drawerContent = {
            ModalDrawerSheet {
                DrawerSheetContent(items, selectedIndex, onItemSelected, header)
            }
        },
        content = content,
    )
}

@Composable
fun MufasaPermanentNavigationDrawer(
    items: List<MufasaNavigationItem>,
    selectedIndex: Int,
    onItemSelected: (index: Int) -> Unit,
    modifier: Modifier = Modifier,
    header: @Composable (ColumnScope.() -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    PermanentNavigationDrawer(
        modifier = modifier,
        drawerContent = {
            PermanentDrawerSheet {
                DrawerSheetContent(items, selectedIndex, onItemSelected, header)
            }
        },
        content = content,
    )
}

@Composable
private fun ColumnScope.DrawerSheetContent(
    items: List<MufasaNavigationItem>,
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
    header: @Composable (ColumnScope.() -> Unit)?,
) {
    if (header != null) {
        header()
    }
    Spacer(Modifier.height(12.dp))
    items.forEachIndexed { index, item ->
        val isSelected = index == selectedIndex
        NavigationDrawerItem(
            label = { Text(item.label) },
            icon = { item.IconWithBadge(isSelected) },
            selected = isSelected,
            onClick = { onItemSelected(index) },
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
        )
    }
}
