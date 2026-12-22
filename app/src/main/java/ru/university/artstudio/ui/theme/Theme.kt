package ru.university.artstudio.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val BeigeColors = lightColorScheme(
    primary = Color(0xFFB85E3C),
    onPrimary = Color.White,
    secondaryContainer = Color(0xFFF0E6DC),
    background = Color(0xFFFDFCFB),
    surface = Color(0xFFFDFCFB),
    surfaceContainer = Color(0xFFF4EFEA),
    surfaceContainerHighest = Color(0xFFFFFFFF)
)

@Composable
fun ArtStudioTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = BeigeColors, typography = Typography, content = content)
}