package com.gabriel.cadernoleve.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = Clay,
    onPrimary = androidx.compose.ui.graphics.Color.White,
    primaryContainer = Color(0xFFFFD8C6),
    onPrimaryContainer = Ink,
    secondary = Leaf,
    onSecondary = androidx.compose.ui.graphics.Color.White,
    background = Sand,
    onBackground = Ink,
    surface = Paper,
    onSurface = Ink,
    surfaceVariant = Color(0xFFF5E8DE),
    onSurfaceVariant = InkSoft,
    outline = OutlineLight,
)

private val DarkColorScheme = darkColorScheme(
    primary = ClayDark,
    onPrimary = Color(0xFF5F260B),
    primaryContainer = Color(0xFF7C3D1E),
    onPrimaryContainer = Color(0xFFFFD8C6),
    secondary = LeafDark,
    onSecondary = Color(0xFF17352A),
    background = SandDark,
    onBackground = Color(0xFFF0E2D8),
    surface = PaperDark,
    onSurface = Color(0xFFF0E2D8),
    surfaceVariant = Color(0xFF413732),
    onSurfaceVariant = Color(0xFFD7C2B5),
    outline = OutlineDark,
)

@Composable
fun CadernoLeveTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content,
    )
}
