package tech.bam.interview.ds.sample.ui.showroom.shape.square

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import tech.bam.interview.ds.element.ShapeElement
import tech.bam.interview.ds.element.SquareElement
import tech.bam.interview.ds.sample.ui.component.TextField
import tech.bam.interview.ds.sample.ui.showroom.ShowroomTopBar
import tech.bam.interview.ds.theme.DSTheme

@Composable
fun SquareElementShowroom(
    squareElement: ShapeElement.Square,
    onTextChanged: (String) -> Unit,
    onClick: () -> Unit,
    onBack: () -> Unit,
) {
    Column(
        modifier = Modifier.background(DSTheme.colors.background.primary),
    ) {
        ShowroomTopBar(
            title = "Square Shape",
            onBack = onBack,
        )
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            TextField(
                modifier = Modifier.fillMaxWidth(),
                text = squareElement.name,
                onTextChanged = onTextChanged,
            )
            SquareElement(element = squareElement, onClick = onClick)
        }
    }
}

@Preview
@Composable
fun SquareElementShowroomPreview() {
    DSTheme {
        var text by remember { mutableStateOf("Square") }
        SquareElementShowroom(
            squareElement = ShapeElement.Square(name = text),
            onTextChanged = { text = it },
            onClick = {},
            onBack = {},
        )
    }
}
