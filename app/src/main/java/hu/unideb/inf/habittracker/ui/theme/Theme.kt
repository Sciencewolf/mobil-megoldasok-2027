package hu.unideb.inf.habittracker.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// A Material 3 színeknek szerepük van. Az "on" kezdetű szín a párja fölé írt szöveg színe:
// a primaryContainer hátterű kártyán a szöveg onPrimaryContainer színű.
// Amit itt nem adunk meg, az a Material 3 alapértelmezett színe marad.
private val DarkColorScheme = darkColorScheme(
    primary = Green80,
    onPrimary = Green20,
    primaryContainer = Green30,
    onPrimaryContainer = Green90
)

private val LightColorScheme = lightColorScheme(
    primary = Green40,
    onPrimary = Color.White,
    primaryContainer = Green90,
    onPrimaryContainer = Green10
)

// A sablon dinamikus színeit (a háttérkép alapján választott színeket) kivettük,
// hogy az app minden készüléken ugyanúgy nézzen ki.
@Composable
fun HabitTrackerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
