package com.example.sipkitk.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary             = NearBlack,
    onPrimary           = Color.White,
    primaryContainer    = Gray200,
    onPrimaryContainer  = NearBlack,
    secondary           = Gray600,
    onSecondary         = Color.White,
    secondaryContainer  = Gray100,
    onSecondaryContainer= Gray900,
    background          = Gray100,
    onBackground        = NearBlack,
    surface             = Color.White,
    onSurface           = NearBlack,
    surfaceVariant      = Gray100,
    onSurfaceVariant    = Gray600,
    outline             = Gray300,
    outlineVariant      = CardBorder,
    error               = StatusRejected,
    onError             = Color.White,
    errorContainer      = StatusRejectedContainer,
    onErrorContainer    = StatusRejected,
)

@Composable
fun SIPKITKTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography  = Typography,
        content     = content
    )
}
