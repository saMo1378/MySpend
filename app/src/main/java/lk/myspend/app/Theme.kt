package lk.myspend.app

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

enum class ThemeMode(val label: String) { System("Use device setting"), Light("Light"), Dark("Dark") }

private val Light = lightColorScheme(
    primary = Color(0xFF0B6B57), onPrimary = Color.White,
    secondaryContainer = Color(0xFFCDE9DF), onSecondaryContainer = Color(0xFF00201A),
    background = Color(0xFFF7FAF8), surface = Color(0xFFF7FAF8),
)
private val Dark = darkColorScheme(
    primary = Color(0xFF7FD6BC), onPrimary = Color(0xFF00382C),
    secondaryContainer = Color(0xFF1F4A3F), onSecondaryContainer = Color(0xFFCDE9DF),
    background = Color(0xFF101513), surface = Color(0xFF101513),
)

@Composable
fun MySpendTheme(dark: Boolean, content: @Composable () -> Unit) =
    MaterialTheme(colorScheme = if (dark) Dark else Light, content = content)
