package app.metcast.weather.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = DarkBlue,
    onPrimary = DarkBackground,
    primaryContainer = DarkBlueContainer,
    onPrimaryContainer = DarkInk,
    background = DarkBackground,
    onBackground = DarkInk,
    surface = Color(0xFF172535),
    onSurface = DarkInk,
    surfaceVariant = DarkBlueContainer,
    onSurfaceVariant = Color(0xFFCBD9E8)
)

private val LightColorScheme = lightColorScheme(
    primary = LightBlue,
    onPrimary = Color.White,
    primaryContainer = LightBlueContainer,
    onPrimaryContainer = LightInk,
    background = LightBackground,
    onBackground = LightInk,
    surface = Color.White,
    onSurface = LightInk,
    surfaceVariant = Color(0xFFEAF1F8),
    onSurfaceVariant = Color(0xFF405569)
)

@Composable
fun WeatherSoftTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
