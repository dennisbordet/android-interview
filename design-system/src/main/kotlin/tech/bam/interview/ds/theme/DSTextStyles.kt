package tech.bam.interview.ds.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import tech.bam.interview.ds.R

@Immutable
data class DSTextStyles(
    val headline1: TextStyle,
    val headline2: TextStyle,
    val headline3: TextStyle,
    val textDefault1: TextStyle,
    val textDefault2: TextStyle,
    val textDefault3: TextStyle,
) {

    companion object {
        private val DefaultDSTextStyles by lazy {
            val interFontFamily = FontFamily(
                Font(R.font.inter_regular, FontWeight.Normal),
                Font(R.font.inter_bold, FontWeight.Bold),
            )
            val headline = TextStyle(
                fontFamily = interFontFamily,
                fontWeight = FontWeight.Bold,
                platformStyle = PlatformTextStyle(includeFontPadding = false),
            )
            val default = TextStyle(
                fontFamily = interFontFamily,
                fontWeight = FontWeight.Normal,
                platformStyle = PlatformTextStyle(includeFontPadding = false),
            )
            DSTextStyles(
                headline1 = headline.copy(
                    fontSize = 33.sp,
                    lineHeight = 40.sp,
                    letterSpacing = 0.66.sp,
                ),
                headline2 = headline.copy(
                    fontSize = 28.sp,
                    lineHeight = 34.sp,
                    letterSpacing = 0.56.sp,
                ),
                headline3 = headline.copy(
                    fontSize = 23.sp,
                    lineHeight = 30.sp,
                    letterSpacing = 0.46.sp,
                ),
                textDefault1 = default.copy(
                    fontSize = 18.sp,
                    lineHeight = 24.sp,
                ),
                textDefault2 = default.copy(
                    fontSize = 16.sp,
                    lineHeight = 22.sp,
                ),
                textDefault3 = default.copy(
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                ),
            )
        }

        operator fun invoke() = DefaultDSTextStyles
    }
}

val LocalDSTextStyles = staticCompositionLocalOf<DSTextStyles> {
    error("Theme : DSTextStyles not initialized")
}
