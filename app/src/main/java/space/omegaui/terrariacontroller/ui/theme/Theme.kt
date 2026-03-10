package space.omegaui.terrariacontroller.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val TerrariaColorScheme = darkColorScheme(
    primary = TerrariaGreen,
    secondary = TerrariaBrown,
    tertiary = TerrariaBlue,
    background = DarkBackground,
    surface = DarkSurface,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = LightText,
    onSurface = LightText
)

@Composable
fun TerrariaControllerTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = TerrariaColorScheme,
        typography = Typography,
        content = content
    )
}
