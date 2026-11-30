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
package com.brandyodhiambo.mufasa.sample

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Inbox
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import com.brandyodhiambo.mufasa.designsystem.components.button.MufasaButton
import com.brandyodhiambo.mufasa.designsystem.components.button.MufasaButtonSize
import com.brandyodhiambo.mufasa.designsystem.components.button.MufasaButtonVariant
import com.brandyodhiambo.mufasa.designsystem.components.button.MufasaExtendedFloatingActionButton
import com.brandyodhiambo.mufasa.designsystem.components.button.MufasaIconButton
import com.brandyodhiambo.mufasa.designsystem.components.display.MufasaAvatar
import com.brandyodhiambo.mufasa.designsystem.components.display.MufasaBadgedIcon
import com.brandyodhiambo.mufasa.designsystem.components.display.MufasaIconContainer
import com.brandyodhiambo.mufasa.designsystem.components.display.MufasaStatusBadge
import com.brandyodhiambo.mufasa.designsystem.components.feedback.MufasaAlertDialog
import com.brandyodhiambo.mufasa.designsystem.components.feedback.MufasaBanner
import com.brandyodhiambo.mufasa.designsystem.components.feedback.MufasaCircularProgressIndicator
import com.brandyodhiambo.mufasa.designsystem.components.feedback.MufasaEmptyState
import com.brandyodhiambo.mufasa.designsystem.components.feedback.MufasaLinearProgressIndicator
import com.brandyodhiambo.mufasa.designsystem.components.feedback.MufasaSkeleton
import com.brandyodhiambo.mufasa.designsystem.components.feedback.MufasaSnackbarHost
import com.brandyodhiambo.mufasa.designsystem.components.feedback.MufasaStatus
import com.brandyodhiambo.mufasa.designsystem.components.input.MufasaDatePickerDialog
import com.brandyodhiambo.mufasa.designsystem.components.input.MufasaDropdownField
import com.brandyodhiambo.mufasa.designsystem.components.input.MufasaOtpTextField
import com.brandyodhiambo.mufasa.designsystem.components.input.MufasaPasswordTextField
import com.brandyodhiambo.mufasa.designsystem.components.input.MufasaSearchField
import com.brandyodhiambo.mufasa.designsystem.components.input.MufasaTextField
import com.brandyodhiambo.mufasa.designsystem.components.layout.MufasaBottomSheet
import com.brandyodhiambo.mufasa.designsystem.components.layout.MufasaCard
import com.brandyodhiambo.mufasa.designsystem.components.layout.MufasaCardVariant
import com.brandyodhiambo.mufasa.designsystem.components.layout.MufasaListItem
import com.brandyodhiambo.mufasa.designsystem.components.layout.MufasaSectionHeader
import com.brandyodhiambo.mufasa.designsystem.components.navigation.MufasaBottomNavigationBar
import com.brandyodhiambo.mufasa.designsystem.components.navigation.MufasaNavigationItem
import com.brandyodhiambo.mufasa.designsystem.components.navigation.MufasaTabRow
import com.brandyodhiambo.mufasa.designsystem.components.navigation.MufasaTopAppBar
import com.brandyodhiambo.mufasa.designsystem.components.selection.MufasaAssistChip
import com.brandyodhiambo.mufasa.designsystem.components.selection.MufasaCheckbox
import com.brandyodhiambo.mufasa.designsystem.components.selection.MufasaFilterChip
import com.brandyodhiambo.mufasa.designsystem.components.selection.MufasaRadioGroup
import com.brandyodhiambo.mufasa.designsystem.components.selection.MufasaSegmentedButtonRow
import com.brandyodhiambo.mufasa.designsystem.components.selection.MufasaSlider
import com.brandyodhiambo.mufasa.designsystem.components.selection.MufasaSwitch
import com.brandyodhiambo.mufasa.designsystem.theme.MufasaTheme
import kotlinx.coroutines.launch

private val bottomNavigationItems =
    listOf(
        MufasaNavigationItem("Home", Icons.Outlined.Home, Icons.Filled.Home),
        MufasaNavigationItem("Alerts", Icons.Outlined.Notifications, Icons.Filled.Notifications, badgeCount = 3),
        MufasaNavigationItem("Profile", Icons.Outlined.Person, Icons.Filled.Person),
        MufasaNavigationItem("Settings", Icons.Outlined.Settings, Icons.Filled.Settings),
    )

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentCatalogScreen(
    userEmail: String,
    onSignOut: () -> Unit,
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()
    var selectedNavigationIndex by remember { mutableIntStateOf(0) }
    var showSignOutDialog by remember { mutableStateOf(false) }
    var showBottomSheet by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }
    val showSnackbar: (String) -> Unit = { message -> coroutineScope.launch { snackbarHostState.showSnackbar(message) } }

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            MufasaTopAppBar(
                title = "Mufasa components",
                subtitle = userEmail,
                scrollBehavior = scrollBehavior,
                actions = {
                    MufasaIconButton(
                        icon = Icons.AutoMirrored.Filled.Logout,
                        contentDescription = "Sign out",
                        onClick = { showSignOutDialog = true },
                    )
                },
            )
        },
        bottomBar = {
            MufasaBottomNavigationBar(
                items = bottomNavigationItems,
                selectedIndex = selectedNavigationIndex,
                onItemSelected = { selectedNavigationIndex = it },
            )
        },
        floatingActionButton = {
            MufasaExtendedFloatingActionButton(text = "New", icon = Icons.Default.Add, onClick = { showBottomSheet = true })
        },
        snackbarHost = { MufasaSnackbarHost(snackbarHostState) },
    ) { innerPadding ->
        LazyColumn(
            contentPadding =
                PaddingValues(
                    top = innerPadding.calculateTopPadding() + 8.dp,
                    bottom =
                        innerPadding.calculateBottomPadding() + 88.dp,
                ),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            buttonsSection(showSnackbar)
            inputsSection(onPickDate = { showDatePicker = true })
            selectionSection()
            feedbackSection(showSnackbar)
            displaySection()
        }
    }

    if (showSignOutDialog) {
        MufasaAlertDialog(
            title = "Sign out?",
            message = "You will need to sign in again to see the catalog.",
            confirmText = "Sign out",
            dismissText = "Cancel",
            isDestructive = true,
            onConfirm = {
                showSignOutDialog = false
                onSignOut()
            },
            onDismissRequest = { showSignOutDialog = false },
        )
    }
    if (showBottomSheet) {
        MufasaBottomSheet(onDismissRequest = { showBottomSheet = false }) {
            Text("Create something", style = MufasaTheme.typography.titleLarge)
            MufasaListItem(headline = "New transfer", leadingContent = { MufasaIconContainer(Icons.Default.Add, null) })
            MufasaListItem(headline = "New reminder", leadingContent = { MufasaIconContainer(Icons.Outlined.CalendarMonth, null) })
        }
    }
    if (showDatePicker) {
        MufasaDatePickerDialog(
            onDateSelected = { millis -> showSnackbar("Picked date: $millis") },
            onDismissRequest = { showDatePicker = false },
        )
    }
}

private fun LazyListScope.section(
    title: String,
    content: @Composable () -> Unit,
) {
    item(key = title) {
        Column {
            MufasaSectionHeader(title = title)
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) { content() }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
private fun LazyListScope.buttonsSection(showSnackbar: (String) -> Unit) =
    section("Buttons") {
        MufasaButtonVariant.entries.forEach { variant ->
            MufasaButton(text = variant.name, onClick = { showSnackbar("${variant.name} clicked") }, variant = variant, fillMaxWidth = true)
        }
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            MufasaButtonSize.entries.forEach { size ->
                MufasaButton(text = size.name, onClick = {}, size = size, variant = MufasaButtonVariant.Tonal)
            }
        }
        var isLoading by remember { mutableStateOf(false) }
        MufasaButton(
            text = if (isLoading) "Tap to stop" else "Tap to load",
            onClick = { isLoading = !isLoading },
            variant = MufasaButtonVariant.Outlined,
            fillMaxWidth = true,
        )
        MufasaButton(text = "Pay now", onClick = {}, isLoading = isLoading, loadingText = "Processing…", fillMaxWidth = true)
    }

private fun LazyListScope.inputsSection(onPickDate: () -> Unit) =
    section("Inputs") {
        var name by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var query by remember { mutableStateOf("") }
        var otp by remember { mutableStateOf("") }
        var country by remember { mutableStateOf<String?>(null) }

        MufasaSearchField(query = query, onQueryChange = { query = it })
        MufasaTextField(
            value = name,
            onValueChange = { name = it },
            label = "Full name",
            leadingIcon = Icons.Outlined.Person,
            supportingText = "As it appears on your ID",
            errorMessage = if (name.length in 1..2) "Name is too short" else null,
        )
        MufasaPasswordTextField(value = password, onValueChange = { password = it })
        MufasaDropdownField(
            options = listOf("Kenya", "Tanzania", "Uganda", "Rwanda"),
            selectedOption = country,
            onOptionSelected = { country = it },
            label = "Country",
        )
        MufasaButton(
            text = "Pick a date",
            onClick = onPickDate,
            variant = MufasaButtonVariant.Outlined,
            leadingIcon = Icons.Outlined.CalendarMonth,
        )
        MufasaOtpTextField(otpValue = otp, onOtpValueChange = { value, _ -> otp = value }, modifier = Modifier.fillMaxWidth())
    }

@OptIn(ExperimentalLayoutApi::class)
private fun LazyListScope.selectionSection() =
    section("Selection") {
        var acceptsTerms by remember { mutableStateOf(true) }
        var notificationsEnabled by remember { mutableStateOf(false) }
        var plan by remember { mutableStateOf("Monthly") }
        var period by remember { mutableStateOf("Week") }
        var amount by remember { mutableFloatStateOf(2_500f) }
        var selectedChips by remember { mutableStateOf(setOf("Food")) }

        MufasaCheckbox(checked = acceptsTerms, onCheckedChange = { acceptsTerms = it }, label = "I accept the terms")
        MufasaSwitch(
            checked = notificationsEnabled,
            onCheckedChange = { notificationsEnabled = it },
            label = "Push notifications",
            description = "Get notified about account activity",
        )
        MufasaRadioGroup(options = listOf("Monthly", "Yearly"), selectedOption = plan, onOptionSelected = { plan = it })
        MufasaSegmentedButtonRow(options = listOf("Day", "Week", "Month"), selectedOption = period, onOptionSelected = { period = it })
        MufasaSlider(
            value = amount,
            onValueChange = { amount = it },
            label = "Amount",
            valueRange = 0f..10_000f,
            valueFormatter = { "KES ${it.toInt()}" },
        )
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Food", "Transport", "Rent", "Fun").forEach { chip ->
                MufasaFilterChip(
                    label = chip,
                    selected = chip in selectedChips,
                    onClick = { selectedChips = if (chip in selectedChips) selectedChips - chip else selectedChips + chip },
                )
            }
            MufasaAssistChip(label = "Add to calendar", onClick = {}, leadingIcon = Icons.Outlined.CalendarMonth)
        }
    }

private fun LazyListScope.feedbackSection(showSnackbar: (String) -> Unit) =
    section("Feedback") {
        MufasaStatus.entries.forEach { status ->
            MufasaBanner(title = status.name, message = "This is a ${status.name.lowercase()} banner.", status = status)
        }
        MufasaBanner(
            message = "Your session will expire soon.",
            status = MufasaStatus.Warning,
            actionText = "Stay signed in",
            onAction = { showSnackbar("Session extended") },
            onDismiss = {},
        )
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            MufasaCircularProgressIndicator()
            MufasaCircularProgressIndicator(progress = 0.7f)
        }
        MufasaLinearProgressIndicator(progress = 0.4f)
        MufasaLinearProgressIndicator()
        MufasaSkeleton(Modifier.fillMaxWidth().height(16.dp))
        MufasaSkeleton(Modifier.fillMaxWidth(0.6f).height(16.dp))
        MufasaEmptyState(
            title = "No transactions yet",
            message = "Your payments will show up here.",
            icon = Icons.Outlined.Inbox,
            actionText = "Make a payment",
            onAction = { showSnackbar("Let's pay!") },
        )
    }

private fun LazyListScope.displaySection() =
    section("Display & layout") {
        var selectedTab by remember { mutableIntStateOf(0) }
        MufasaTabRow(tabs = listOf("Overview", "Activity", "Details"), selectedIndex = selectedTab, onTabSelected = { selectedTab = it })
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MufasaAvatar(name = "Brandy Odhiambo")
            MufasaAvatar(name = "Simba", size = 40.dp)
            MufasaBadgedIcon(icon = Icons.Outlined.Notifications, contentDescription = "Notifications", badgeCount = 5)
            MufasaStatusBadge(text = "Paid", status = MufasaStatus.Success)
            MufasaStatusBadge(text = "Pending", status = MufasaStatus.Warning)
        }
        MufasaCardVariant.entries.forEach { variant ->
            MufasaCard(modifier = Modifier.fillMaxWidth(), variant = variant, onClick = {}) {
                Text("${variant.name} card", style = MufasaTheme.typography.titleMedium)
                Text("Cards group related content.", style = MufasaTheme.typography.bodyMedium)
            }
        }
        MufasaCard(modifier = Modifier.fillMaxWidth(), variant = MufasaCardVariant.Outlined, contentPadding = 0.dp) {
            MufasaListItem(
                headline = "Account settings",
                supportingText = "Password, security, devices",
                leadingContent = { MufasaIconContainer(Icons.Outlined.Settings, null, modifier = Modifier.size(40.dp)) },
                trailingContent = { Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null) },
                onClick = {},
            )
        }
    }
