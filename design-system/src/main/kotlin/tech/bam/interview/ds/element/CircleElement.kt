package tech.bam.interview.ds.element

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import tech.bam.interview.ds.theme.DSTheme

@Composable
fun CircleElement(
    modifier: Modifier = Modifier,
    element: ShapeElement.Circle,
    onClick: () -> Unit,
) {
    Box(
        modifier = modifier
            .clip(CircleShape)
            .background(DSTheme.colors.background.secondary)
            .padding(20.dp)
            .clip(CircleShape)
            .background(DSTheme.colors.background.tertiary)
            .size(100.dp)
            .clickable { onClick() },
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = element.name,
            style = DSTheme.textStyles.textDefault3,
            color = DSTheme.colors.content.primary,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Preview
@Composable
fun CircleElementPreview() {
    DSTheme {
        CircleElement(
            element = ShapeElement.Circle("Circle"),
            onClick = {},
        )
    }
}
