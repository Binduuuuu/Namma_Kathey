package com.nammakathey.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Sky = Color(0xFF67C8F1)
val DeepTeal = Color(0xFF007C89)
val Mint = Color(0xFF8EF0CD)
val Sunshine = Color(0xFFF5CF2E)
val Cream = Color(0xFFFFFDF6)
val Ink = Color(0xFF17323A)
val Coral = Color(0xFFFF7A7A)

private val NammaColors = lightColorScheme(
    primary = DeepTeal,
    onPrimary = Color.White,
    secondary = Sunshine,
    tertiary = Mint,
    background = Cream,
    surface = Color.White,
    onBackground = Ink,
    onSurface = Ink
)

@Composable
fun NammaKatheyTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = NammaColors,
        typography = MaterialTheme.typography,
        content = content
    )
}
