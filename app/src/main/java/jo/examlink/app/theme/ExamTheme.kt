package jo.examlink.app.theme

import android.app.Activity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import jo.examlink.app.R

enum class AppThemeMode(val id: String, val labelAr: String, val previewColor: Color) {
    WHITE("white", "أبيض", Color(0xFFFFFFFF)),
    BLACK("black", "أسود", Color(0xFF0E0E0E)),
    BROWN("brown", "بني", Color(0xFF33231A));

    companion object {
        fun fromId(id: String?): AppThemeMode =
            entries.firstOrNull { it.id == id } ?: WHITE
    }
}

data class ExamColors(
    val mode: AppThemeMode,
    val background: Color,
    val surface: Color,
    val surfaceMuted: Color,
    val surfaceStrong: Color,
    val border: Color,
    val borderStrong: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textMuted: Color,
    val primary: Color,
    val onPrimary: Color,
    val chipSelectedBg: Color,
    val chipSelectedText: Color,
    val chipUnselectedBg: Color,
    val chipUnselectedText: Color,
    val isLight: Boolean
)

val WhiteExamColors = ExamColors(
    mode = AppThemeMode.WHITE,
    background = Color(0xFFFFFFFF),
    surface = Color(0xFFF5F5F5),
    surfaceMuted = Color(0xFFEBEBEB),
    surfaceStrong = Color(0xFF1A1A1A),
    border = Color(0xFFD4D4D4),
    borderStrong = Color(0xFF111111),
    textPrimary = Color(0xFF111111),
    textSecondary = Color(0xFF4F4F4F),
    textMuted = Color(0xFF707070),
    primary = Color(0xFF111111),
    onPrimary = Color(0xFFFFFFFF),
    chipSelectedBg = Color(0xFF111111),
    chipSelectedText = Color(0xFFFFFFFF),
    chipUnselectedBg = Color(0xFFF5F5F5),
    chipUnselectedText = Color(0xFF1E1E1E),
    isLight = true
)

val BlackExamColors = ExamColors(
    mode = AppThemeMode.BLACK,
    background = Color(0xFF0B0B0B),
    surface = Color(0xFF171717),
    surfaceMuted = Color(0xFF232323),
    surfaceStrong = Color(0xFFEDEDED),
    border = Color(0xFF313131),
    borderStrong = Color(0xFFEAEAEA),
    textPrimary = Color(0xFFF2F2F2),
    textSecondary = Color(0xFFADADAD),
    textMuted = Color(0xFF848484),
    primary = Color(0xFFF2F2F2),
    onPrimary = Color(0xFF0B0B0B),
    chipSelectedBg = Color(0xFFF2F2F2),
    chipSelectedText = Color(0xFF0B0B0B),
    chipUnselectedBg = Color(0xFF171717),
    chipUnselectedText = Color(0xFFE2E2E2),
    isLight = false
)

val BrownExamColors = ExamColors(
    mode = AppThemeMode.BROWN,
    background = Color(0xFF2B1F18),
    surface = Color(0xFF382920),
    surfaceMuted = Color(0xFF463428),
    surfaceStrong = Color(0xFFE5D2BF),
    border = Color(0xFF5A4336),
    borderStrong = Color(0xFFE0CBB5),
    textPrimary = Color(0xFFF4EBE2),
    textSecondary = Color(0xFFCBB6A2),
    textMuted = Color(0xFFA68E7A),
    primary = Color(0xFFE0CBB5),
    onPrimary = Color(0xFF231711),
    chipSelectedBg = Color(0xFFE0CBB5),
    chipSelectedText = Color(0xFF231711),
    chipUnselectedBg = Color(0xFF382920),
    chipUnselectedText = Color(0xFFEFE4D9),
    isLight = false
)

val LocalExamColors = staticCompositionLocalOf { WhiteExamColors }

val ArabicFontFamily = FontFamily(
    Font(R.font.ibm_plex_sans_arabic_regular, FontWeight.Normal),
    Font(R.font.ibm_plex_sans_arabic_medium, FontWeight.Medium),
    Font(R.font.ibm_plex_sans_arabic_semibold, FontWeight.SemiBold),
    Font(R.font.ibm_plex_sans_arabic_bold, FontWeight.Bold)
)

private val ExamTypography = Typography(
    headlineMedium = TextStyle(
        fontFamily = ArabicFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 30.sp
    ),
    titleLarge = TextStyle(
        fontFamily = ArabicFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        lineHeight = 26.sp
    ),
    titleMedium = TextStyle(
        fontFamily = ArabicFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),
    titleSmall = TextStyle(
        fontFamily = ArabicFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = ArabicFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 23.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = ArabicFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 20.sp
    ),
    bodySmall = TextStyle(
        fontFamily = ArabicFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 18.sp
    ),
    labelLarge = TextStyle(
        fontFamily = ArabicFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    labelMedium = TextStyle(
        fontFamily = ArabicFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),
    labelSmall = TextStyle(
        fontFamily = ArabicFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 15.sp
    )
)

fun paletteFor(mode: AppThemeMode): ExamColors = when (mode) {
    AppThemeMode.WHITE -> WhiteExamColors
    AppThemeMode.BLACK -> BlackExamColors
    AppThemeMode.BROWN -> BrownExamColors
}

private fun toMaterialScheme(c: ExamColors): ColorScheme =
    if (c.isLight) {
        lightColorScheme(
            primary = c.primary,
            onPrimary = c.onPrimary,
            secondary = c.textSecondary,
            onSecondary = c.background,
            background = c.background,
            onBackground = c.textPrimary,
            surface = c.surface,
            onSurface = c.textPrimary,
            surfaceVariant = c.surfaceMuted,
            onSurfaceVariant = c.textSecondary,
            outline = c.border,
            outlineVariant = c.border,
            error = c.textPrimary,
            onError = c.background
        )
    } else {
        darkColorScheme(
            primary = c.primary,
            onPrimary = c.onPrimary,
            secondary = c.textSecondary,
            onSecondary = c.background,
            background = c.background,
            onBackground = c.textPrimary,
            surface = c.surface,
            onSurface = c.textPrimary,
            surfaceVariant = c.surfaceMuted,
            onSurfaceVariant = c.textSecondary,
            outline = c.border,
            outlineVariant = c.border,
            error = c.textPrimary,
            onError = c.background
        )
    }

@Composable
fun ExamLinkTheme(
    mode: AppThemeMode,
    content: @Composable () -> Unit
) {
    val colors = paletteFor(mode)
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            window.statusBarColor = colors.background.toArgb()
            window.navigationBarColor = colors.surface.toArgb()
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = colors.isLight
            controller.isAppearanceLightNavigationBars = colors.isLight
        }
    }

    CompositionLocalProvider(
        LocalExamColors provides colors,
        LocalLayoutDirection provides LayoutDirection.Rtl
    ) {
        MaterialTheme(
            colorScheme = toMaterialScheme(colors),
            typography = ExamTypography,
            content = content
        )
    }
}
