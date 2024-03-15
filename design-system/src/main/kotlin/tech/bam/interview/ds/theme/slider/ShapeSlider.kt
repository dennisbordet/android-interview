package tech.bam.interview.ds.theme.slider

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import tech.bam.interview.ds.element.CircleElement
import tech.bam.interview.ds.element.ShapeElement
import tech.bam.interview.ds.element.SquareElement
import tech.bam.interview.ds.theme.DSTheme

@Composable
fun ShapeSlider(
    list: List<ShapeElement>,
    onClick: (Int, ShapeElement) -> Unit,
    slider: Slider,
    load: () -> Unit,
) {
    Column {
        val paddingTop = 8.dp
        val spacer = 16.dp
        Text(
            modifier = Modifier.padding(
                top = 8.dp,
                start = 16.dp,
                end = 16.dp,
                bottom = spacer,
            ),
            text = "Shape slider",
            style = DSTheme.textStyles.textDefault1,
        )
        LazyRow(verticalAlignment = Alignment.CenterVertically) {
            itemsIndexed(list) { i, it ->
                var elm = it
                if (i == 0) {
                    Spacer(modifier = Modifier.width(16.dp))
                }
                val onClick = { onClick(i, elm) }
                Box(Modifier.padding(vertical = 8.dp),) {
                    if (elm is ShapeElement.Circle) {
                        CircleElement(element = it as ShapeElement.Circle, onClick = { onClick() })
                    }
                    if (elm is ShapeElement.Square) {
                        SquareElement(element = it as ShapeElement.Square, onClick = { onClick() })
                    }
                }
                Spacer(Modifier.width(16.dp))
                if (i == list.size - 1 && slider == Slider.PartiallyLoaded) {
                    load()
                    CircularProgressIndicator(color = DSTheme.colors.content.primary)
                }
                if (i == list.size - 1) {
                    if (i == list.size - 1 && slider == Slider.LoadingError) {
                        Text("Error loading more")
                    }
                    if (i == list.size - 1 && slider == Slider.FullyLoaded) {
                        Text("Fully loaded")
                    }
                    Spacer(Modifier.width(16.dp))
                }
            }
        }
    }
}

@Preview
@Composable
fun ShapeSliderPreview() {
    DSTheme {
        val elements = listOf(
            ShapeElement.Circle("Circle 1"),
            ShapeElement.Square("Square 2"),
            ShapeElement.Circle("Circle 3"),
            ShapeElement.Square("Square 4"),
        )
        ShapeSlider(
            list = elements,
            onClick = { _, _ -> },
            slider = Slider.PartiallyLoaded,
            load = { },
        )
    }
}
