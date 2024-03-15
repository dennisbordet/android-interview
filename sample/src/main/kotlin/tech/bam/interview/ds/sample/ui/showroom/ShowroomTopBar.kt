package tech.bam.interview.ds.sample.ui.showroom

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import tech.bam.interview.ds.theme.DSTheme

@Composable
fun ShowroomTopBar(
    modifier: Modifier = Modifier,
    title: String,
    onBack: () -> Unit,
) {
    val lineColor = DSTheme.colors.content.tertiary
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(DSTheme.colors.background.primary)
            .drawBehind {
                val margin = 16.dp.toPx()
                drawLine(
                    strokeWidth = 1f,
                    color = lineColor,
                    start = Offset(margin, size.height),
                    end = Offset(size.width - margin, size.height)
                )
            }
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onBack) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = DSTheme.colors.content.primary,
            )
        }
        Text(
            text = title,
            style = DSTheme.textStyles.headline3,
            color = DSTheme.colors.content.primary,
        )
    }
}

@Preview
@Composable
fun ShowroomTopBarPreview() {
    DSTheme {
        ShowroomTopBar(
            title = "Showroom",
            onBack = {},
        )
    }
}
