@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package lk.myspend.app

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp

private enum class Tab(val label: String, val icon: ImageVector, val empty: String) {
    Home("Home", Icons.Filled.Home, "Your monthly spending summary will appear here."),
    Transactions("Transactions", Icons.Filled.List, "No transactions yet. Adding them isn’t available in this version."),
    Budgets("Budgets", Icons.Filled.DateRange, "No budgets yet. Setting them isn’t available in this version."),
    Insights("Insights", Icons.Filled.Info, "Charts will appear here once transactions can be recorded."),
    Settings("Settings", Icons.Filled.Settings, ""),
}

@Composable
fun AppShell(mode: ThemeMode, onModeChange: (ThemeMode) -> Unit) {
    var tab by rememberSaveable { mutableStateOf(Tab.Home) }
    BackHandler(enabled = tab != Tab.Home) { tab = Tab.Home }
    Scaffold(
        topBar = { TopAppBar(title = { Text(if (tab == Tab.Home) "MySpend" else tab.label) }) },
        bottomBar = {
            NavigationBar {
                Tab.entries.forEach {
                    NavigationBarItem(
                        selected = it == tab,
                        onClick = { tab = it },
                        icon = { Icon(it.icon, contentDescription = it.label) },
                        label = { Text(it.label, maxLines = 1) },
                        alwaysShowLabel = false,
                    )
                }
            }
        },
    ) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(24.dp),
        ) {
            if (tab == Tab.Settings) ThemeSettings(mode, onModeChange)
            else Text(tab.empty, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
private fun ThemeSettings(mode: ThemeMode, onModeChange: (ThemeMode) -> Unit) {
    Text("Theme", style = MaterialTheme.typography.titleMedium)
    Column(Modifier.selectableGroup()) {
        ThemeMode.entries.forEach {
            Row(
                Modifier.fillMaxWidth().heightIn(min = 56.dp)
                    .selectable(selected = it == mode, role = Role.RadioButton) { onModeChange(it) },
                verticalAlignment = Alignment.CenterVertically,
            ) {
                RadioButton(selected = it == mode, onClick = null)
                Spacer(Modifier.width(16.dp))
                Text(it.label)
            }
        }
    }
}
