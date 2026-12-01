package com.example.listadecompras.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = BabyPinkDarkPrimary,
    onPrimary = BabyPinkDarkOnPrimary,
    primaryContainer = BabyPinkDarkPrimaryContainer,
    onPrimaryContainer = BabyPinkDarkOnPrimaryContainer,
    secondary = BabyPinkDarkSecondary,
    onSecondary = BabyPinkDarkOnSecondary,
    secondaryContainer = BabyPinkDarkSecondaryContainer,
    onSecondaryContainer = BabyPinkDarkOnSecondaryContainer,
    background = BabyPinkDarkBackground,
    onBackground = BabyPinkDarkOnBackground,
    surface = BabyPinkDarkSurface,
    onSurface = BabyPinkDarkOnSurface,
    surfaceVariant = BabyPinkDarkSurfaceVariant,
    onSurfaceVariant = BabyPinkDarkOnSurfaceVariant,
)

private val LightColorScheme = lightColorScheme(
    primary = BabyPinkLightPrimary,
    onPrimary = BabyPinkLightOnPrimary,
    primaryContainer = BabyPinkLightPrimaryContainer,
    onPrimaryContainer = BabyPinkLightOnPrimaryContainer,
    secondary = BabyPinkLightSecondary,
    onSecondary = BabyPinkLightOnSecondary,
    secondaryContainer = BabyPinkLightSecondaryContainer,
    onSecondaryContainer = BabyPinkLightOnSecondaryContainer,
    background = BabyPinkLightBackground,
    onBackground = BabyPinkLightOnBackground,
    surface = BabyPinkLightSurface,
    onSurface = BabyPinkLightOnSurface,
    surfaceVariant = BabyPinkLightSurfaceVariant,
    onSurfaceVariant = BabyPinkLightOnSurfaceVariant,
)

@Composable
fun ListaDeComprasTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S -> {
            val context = androidx.compose.ui.platform.LocalContext.current
            if (darkTheme) androidx.compose.material3.dynamicDarkColorScheme(context) else androidx.compose.material3.dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
