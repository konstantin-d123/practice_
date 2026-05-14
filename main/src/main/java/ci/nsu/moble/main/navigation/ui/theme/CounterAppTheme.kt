package ci.nsu.moble.main.navigation.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF4CAF50),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF1B5E20),
    onPrimaryContainer = Color(0xFFC8E6C9),
    secondary = Color(0xFFFF9800),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE65100),
    onSecondaryContainer = Color(0xFFFFE0B2),
    tertiary = Color(0xFFF44336),
    onTertiary = Color(0xFFFFFFFF),
    error = Color(0xFFCF6679),
    onError = Color(0xFFFFFFFF),
    background = Color(0xFF121212),
    onBackground = Color(0xFFFFFFFF),
    surface = Color(0xFF1E1E1E),
    onSurface = Color(0xFFFFFFFF),
    onSurfaceVariant = Color(0xFFB0BEC5),
    outline = Color(0xFF424242),
    outlineVariant = Color(0xFF303030)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF4CAF50),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE8F5E9),
    onPrimaryContainer = Color(0xFF1B5E20),
    secondary = Color(0xFFFF9800),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFF3E0),
    onSecondaryContainer = Color(0xFFE65100),
    tertiary = Color(0xFFF44336),
    onTertiary = Color(0xFFFFFFFF),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    background = Color(0xFFFFFBFE),
    onBackground = Color(0xFF1C1B1F),
    surface = Color(0xFFFFFBFE),
    onSurface = Color(0xFF1C1B1F),
    onSurfaceVariant = Color(0xFF49454F),
    outline = Color(0xFF79747E),
    outlineVariant = Color(0xFFCAC4D0)
)

@Composable
fun CounterAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    val typography = Typography(
        displayLarge = Typography().displayLarge.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Bold),
        displayMedium = Typography().displayMedium.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Bold),
        displaySmall = Typography().displaySmall.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Bold),
        titleLarge = Typography().titleLarge.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Medium),
        titleMedium = Typography().titleMedium.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Medium),
        titleSmall = Typography().titleSmall.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Medium),
        bodyLarge = Typography().bodyLarge.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Normal),
        bodyMedium = Typography().bodyMedium.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Normal),
        bodySmall = Typography().bodySmall.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Normal)
    )

    MaterialTheme(
        colorScheme = colorScheme,
        typography = typography,
        content = content
    )
}