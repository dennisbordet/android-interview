package tech.bam.interview.ds.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember

@Composable
fun DSTheme(
    colorScheme: ColorScheme = MaterialTheme.colorScheme,
    shapes: Shapes = MaterialTheme.shapes,
    typography: Typography = MaterialTheme.typography,
    content: @Composable () -> Unit,
) {
    val dSColors = remember { DSColors() }
    val dSRadius = remember { DSRadius() }
    val dSTextStyles = remember { DSTextStyles() }

    CompositionLocalProvider(
        LocalContentColor provides dSColors.content.primary,
        LocalTextStyle provides dSTextStyles.textDefault1,
        LocalDSColors provides dSColors,
        LocalDSRadius provides dSRadius,
        LocalDSTextStyles provides dSTextStyles,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            shapes = shapes,
            typography = typography,
            content = content,
        )
    }
}

object DSTheme {
    val colors: DSColors
        @Composable
        get() = LocalDSColors.current
    val radius: DSRadius
        @Composable
        get() = LocalDSRadius.current
    val textStyles: DSTextStyles
        @Composable
        get() = LocalDSTextStyles.current
}
