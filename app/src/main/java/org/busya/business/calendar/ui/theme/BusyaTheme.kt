package org.busya.business.calendar.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

data class BusyaPalette(
    val isDark: Boolean,
    val bg: Color,
    val surface: Color,
    val surface2: Color,
    val surface3: Color,
    val border: Color,
    val borderStrong: Color,
    val text: Color,
    val text2: Color,
    val text3: Color,
    val accent: Color,
    val accentInk: Color,
    val accentSoft: Color,
    val ok: Color,
    val warn: Color,
    val danger: Color,
    val info: Color
)

fun parseHexColor(hex: String, fallback: Color = Color(0xFFD4AF37)): Color {
    return try {
        val clean = hex.trim().removePrefix("#")
        val full = if (clean.length == 3) clean.map { "$it$it" }.joinToString("") else clean
        Color(android.graphics.Color.parseColor("#$full"))
    } catch (_: Exception) {
        fallback
    }
}

fun contrastInk(bg: Color): Color = if (bg.luminance() > 0.45f) Color(0xFF120F05) else Color.White

fun buildPalette(theme: String, accentHex: String): BusyaPalette {
    val accent = parseHexColor(accentHex)
    val accentInk = contrastInk(accent)
    val accentSoft = accent.copy(alpha = 0.16f)

    return when (theme) {
        "dark" -> BusyaPalette(
            isDark = true,
            bg = Color(0xFF0C1018),
            surface = Color(0xFF131824),
            surface2 = Color(0xFF1A2233),
            surface3 = Color(0xFF232D42),
            border = Color(0xFF263047),
            borderStrong = Color(0xFF364463),
            text = Color(0xFFEEF2FB),
            text2 = Color(0xFFB4BFD6),
            text3 = Color(0xFF7F8CA8),
            accent = accent,
            accentInk = accentInk,
            accentSoft = accentSoft,
            ok = Color(0xFF2ECC71),
            warn = Color(0xFFF5B041),
            danger = Color(0xFFEF5350),
            info = Color(0xFF4FC3F7)
        )
        "amoled" -> BusyaPalette(
            isDark = true,
            bg = Color(0xFF000000),
            surface = Color(0xFF050507),
            surface2 = Color(0xFF0D0D11),
            surface3 = Color(0xFF16161C),
            border = Color(0xFF23232C),
            borderStrong = Color(0xFF3A3A47),
            text = Color(0xFFF7F7FB),
            text2 = Color(0xFFB6B8C4),
            text3 = Color(0xFF7A7D8C),
            accent = accent,
            accentInk = accentInk,
            accentSoft = accentSoft,
            ok = Color(0xFF2ECC71),
            warn = Color(0xFFF5B041),
            danger = Color(0xFFEF5350),
            info = Color(0xFF4FC3F7)
        )
        "light" -> BusyaPalette(
            isDark = false,
            bg = Color(0xFFF4F1EA),
            surface = Color(0xFFFFFFFF),
            surface2 = Color(0xFFF8F5EE),
            surface3 = Color(0xFFEDE8DB),
            border = Color(0xFFDFD6C1),
            borderStrong = Color(0xFFC4B590),
            text = Color(0xFF161410),
            text2 = Color(0xFF4B4536),
            text3 = Color(0xFF766D57),
            accent = accent,
            accentInk = accentInk,
            accentSoft = accentSoft,
            ok = Color(0xFF15803D),
            warn = Color(0xFFB45309),
            danger = Color(0xFFDC2626),
            info = Color(0xFF0284C7)
        )
        else -> BusyaPalette( // gold default
            isDark = true,
            bg = Color(0xFF070708),
            surface = Color(0xFF101013),
            surface2 = Color(0xFF17171C),
            surface3 = Color(0xFF222129),
            border = Color(0x2ED4AF37),
            borderStrong = Color(0x6BD4AF37),
            text = Color(0xFFF6F1E3),
            text2 = Color(0xFFCBC1A7),
            text3 = Color(0xFF8F856B),
            accent = accent,
            accentInk = accentInk,
            accentSoft = accentSoft,
            ok = Color(0xFF2ECC71),
            warn = Color(0xFFF5B041),
            danger = Color(0xFFEF5350),
            info = Color(0xFF4FC3F7)
        )
    }
}

val LocalBusyaPalette = staticCompositionLocalOf { buildPalette("gold", "#d4af37") }

@Composable
fun BusyaTheme(theme: String, accentHex: String, content: @Composable () -> Unit) {
    val palette = buildPalette(theme, accentHex)
    val scheme = if (palette.isDark) {
        darkColorScheme(
            primary = palette.accent,
            onPrimary = palette.accentInk,
            background = palette.bg,
            surface = palette.surface,
            surfaceVariant = palette.surface2,
            onBackground = palette.text,
            onSurface = palette.text,
            onSurfaceVariant = palette.text2,
            outline = palette.border,
            error = palette.danger
        )
    } else {
        lightColorScheme(
            primary = palette.accent,
            onPrimary = palette.accentInk,
            background = palette.bg,
            surface = palette.surface,
            surfaceVariant = palette.surface2,
            onBackground = palette.text,
            onSurface = palette.text,
            onSurfaceVariant = palette.text2,
            outline = palette.border,
            error = palette.danger
        )
    }

    CompositionLocalProvider(LocalBusyaPalette provides palette) {
        MaterialTheme(
            colorScheme = scheme,
            content = content
        )
    }
}
