package tech.bam.interview.ds.element

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import tech.bam.interview.ds.theme.DSTheme

@Composable
fun SquareElement(
    modifier: Modifier = Modifier,
    element: ShapeElement.Square,
    onClick: () -> Unit,
) {
    Box(
        modifier = modifier
            .background(DSTheme.colors.background.secondary)
            .padding(20.dp)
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
fun SquareElementPreview() {
    DSTheme {
        SquareElement(
            element = ShapeElement.Square("Square"),
            onClick = {},
        )
    }
}
