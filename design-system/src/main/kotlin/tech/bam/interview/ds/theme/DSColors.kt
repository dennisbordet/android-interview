package tech.bam.interview.ds.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class DSColors(
    val background: Background,
    val content: Content,
) {
    data class Background(
        val primary: Color,
        val secondary: Color,
        val tertiary: Color,
    )

    data class Content(
        val primary: Color,
        val secondary: Color,
        val tertiary: Color,
    )

    companion object {
        operator fun invoke() = DSColors(
            background = Background(
                primary = Color(0xFF03001E),
                secondary = Color(0xFF121026),
                tertiary = Color(0xFF222036),
            ),
            content = Content(
                primary = Color(0xFFFAFAFF),
                secondary = Color(0xFFB6B5BD),
                tertiary = Color(0xFF73727D),
            ),
        )
    }
}

val LocalDSColors = staticCompositionLocalOf<DSColors> {
    error("Theme : DSColors not initialized")
}
