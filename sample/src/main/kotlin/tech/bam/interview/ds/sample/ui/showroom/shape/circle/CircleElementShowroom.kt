package tech.bam.interview.ds.sample.ui.showroom.shape.circle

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
import tech.bam.interview.ds.element.CircleElement
import tech.bam.interview.ds.element.ShapeElement
import tech.bam.interview.ds.sample.ui.component.TextField
import tech.bam.interview.ds.sample.ui.showroom.ShowroomTopBar
import tech.bam.interview.ds.theme.DSTheme

@Composable
fun CircleElementShowroom(
    circleElement: ShapeElement.Circle,
    onTextChanged: (String) -> Unit,
    onClick: () -> Unit,
    onBack: () -> Unit,
) {
    Column(
        modifier = Modifier.background(DSTheme.colors.background.primary),
    ) {
        ShowroomTopBar(
            title = "Circle Shape",
            onBack = onBack,
        )
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            TextField(
                modifier = Modifier.fillMaxWidth(),
                text = circleElement.name,
                onTextChanged = onTextChanged,
            )
            CircleElement(element = circleElement, onClick = onClick)
        }
    }
}

@Preview
@Composable
fun CircleElementShowroomPreview() {
    DSTheme {
        var text by remember { mutableStateOf("Circle") }
        CircleElementShowroom(
            circleElement = ShapeElement.Circle(name = text),
            onTextChanged = { text = it },
            onClick = {},
            onBack = {},
        )
    }
}
