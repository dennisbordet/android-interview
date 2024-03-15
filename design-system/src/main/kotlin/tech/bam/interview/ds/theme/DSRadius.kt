package tech.bam.interview.ds.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.ZeroCornerSize
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

@Immutable
data class DSRadius(
    val radiusNull: Shape = RoundedCornerShape(ZeroCornerSize),
    val radiusXxs: Shape = RoundedCornerShape(3.dp),
    val radiusXs: Shape = RoundedCornerShape(4.dp),
    val radiusSm: Shape = RoundedCornerShape(8.dp),
    val radiusMd: Shape = RoundedCornerShape(16.dp),
    val radiusLg: Shape = RoundedCornerShape(24.dp),
)

val LocalDSRadius = staticCompositionLocalOf<DSRadius> {
    error("Theme : DSRadius not initialized")
}
