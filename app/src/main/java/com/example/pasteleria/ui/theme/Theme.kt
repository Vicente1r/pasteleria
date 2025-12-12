package com.example.pasteleria.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// Esquema Oscuro (Dark Mode)
private val DarkColorScheme = darkColorScheme(
    primary = CafeClaro, // Café claro como principal
    onPrimary = BlancoNieve,
    primaryContainer = CafeTierra,
    onPrimaryContainer = CafeClaroContainer,

    secondary = VerdeMusgo, // Verde para elementos secundarios
    onSecondary = BlancoNieve,
    secondaryContainer = VerdeBosque,
    onSecondaryContainer = Color(0xFFC8E6C9),

    tertiary = AmarilloCosecha, // Amarillo para destaques
    onTertiary = GrisCarbon,
    tertiaryContainer = Color(0xFFFFA000),
    onTertiaryContainer = GrisCarbon,

    error = RojoError,
    onError = BlancoNieve,

    background = Color(0xFF121212),
    onBackground = Color(0xFFE0E0E0),
    surface = Color(0xFF1E1E1E),
    onSurface = Color(0xFFE0E0E0),

    surfaceVariant = Color(0xFF424242),
    onSurfaceVariant = Color(0xFFBDBDBD),
    outline = Color(0xFF8D8D8D)
)

// Esquema Claro (Light Mode)
private val LightColorScheme = lightColorScheme(
    primary = CafeClaro, // Café Claro es ahora el protagonista
    onPrimary = BlancoNieve,
    primaryContainer = CafeClaroContainer,
    onPrimaryContainer = CafeTierra,

    secondary = VerdeBosque, // El verde pasa a ser secundario (botones de acción secundaria, FABs, etc.)
    onSecondary = BlancoNieve,
    secondaryContainer = Color(0xFFC8E6C9), // Verde muy claro
    onSecondaryContainer = VerdeBosque,

    tertiary = AmarilloCosecha,
    onTertiary = GrisCarbon,
    tertiaryContainer = Color(0xFFFFECB3),
    onTertiaryContainer = Color(0xFF3E2723),

    error = RojoError,
    onError = BlancoNieve,

    background = BlancoHueso,
    onBackground = GrisCarbon,
    surface = BlancoNieve,
    onSurface = GrisCarbon,

    surfaceVariant = GrisClaro,
    onSurfaceVariant = GrisPiedra,
    outline = CafeMadera // Bordes en tono madera suave
)

@Composable
fun PasteleriaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, 
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // La barra de estado toma el color Café Claro
            window.statusBarColor = colorScheme.primary.toArgb()
            // Iconos blancos en la barra de estado
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography, 
        content = content
    )
}