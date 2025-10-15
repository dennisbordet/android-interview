package tech.bam.interview.ds.sample.ui.showroom

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import kotlinx.coroutines.launch
import tech.bam.interview.ds.element.ShapeElement
import tech.bam.interview.ds.theme.DSTheme
import tech.bam.interview.ds.theme.slider.ShapeSlider
import tech.bam.interview.ds.theme.slider.Slider
import java.lang.Thread.sleep

@Composable
fun ShapeSliderShowroom(
    navHostController: NavHostController?,
) {
    Column(
        modifier = Modifier
            .background(color = DSTheme.colors.background.primary)
            .fillMaxSize()
            .statusBarsPadding(),
    ) {
        ShowroomTopBar(title = "Shape Slider", onBack = { navHostController?.navigate("home") })
        val page = remember { mutableIntStateOf(0) }
        var a = if (page.intValue < 3) Slider.PartiallyLoaded else Slider.FullyLoaded
        val elements = listOf(
            ShapeElement.Circle("Circle 1"),
            ShapeElement.Square("Square 2"),
            ShapeElement.Circle("Circle 3"),
            ShapeElement.Square("Square 4"),
        )
        val elementsState = remember { mutableStateOf(elements) }
        val current = LocalContext.current
        val scope = rememberCoroutineScope()
        ShapeSlider(
            list = elementsState.value,
            onClick = { a, b ->
                Toast.makeText(current, "Element $a clicked : $b", Toast.LENGTH_SHORT).show()
            },
            slider = a,
            load = {
                scope.launch {
                    // Simulate loading
                    sleep(1000)

                    if (page.intValue == 3) {
                        a = Slider.FullyLoaded
                    } else {
                        Toast.makeText(current, "Load more", Toast.LENGTH_SHORT).show()
                        page.intValue++
                        elementsState.value = elementsState.value + listOf(
                            ShapeElement.Circle("Circle ${page.intValue * 4 + 1}"),
                            ShapeElement.Square("Square ${page.intValue * 4 + 2}"),
                            ShapeElement.Circle("Circle ${page.intValue * 4 + 3}"),
                            ShapeElement.Square("Square ${page.intValue * 4 + 4}"),
                        )
                    }
                }
            },
        )
    }
}

@Preview
@Composable
fun Preview() {
    DSTheme {
        ShapeSliderShowroom(navHostController = null)
    }
}
