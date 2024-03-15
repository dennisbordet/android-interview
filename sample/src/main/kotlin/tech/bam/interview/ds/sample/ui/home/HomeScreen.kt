package tech.bam.interview.ds.sample.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import tech.bam.interview.ds.sample.ui.base.UiScreen
import tech.bam.interview.ds.sample.ui.showroom.shape.circle.CircleElementShowroomScreen
import tech.bam.interview.ds.sample.ui.showroom.shape.square.SquareElementShowroomScreen
import tech.bam.interview.ds.theme.DSTheme

object HomeScreen : UiScreen<HomeViewModel> {
    override val route: String = "home"

    @Composable
    override fun Content(navHostController: NavHostController, viewModel: HomeViewModel) {
        val state by viewModel.uiState.collectAsState()
        Box(
            modifier = Modifier
                .background(color = DSTheme.colors.background.primary)
                .fillMaxSize()
                .statusBarsPadding(),
        ) {
            when (state) {
                HomeState.Loading -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    CircularProgressIndicator(color = DSTheme.colors.content.primary)
                }

                HomeState.Loaded -> HomeScreenContent(
                    navHostController = navHostController,
                    onCircleShapeShowroomClick = { viewModel.triggerAction(HomeAction.OnCircleShapeShowroomClick) },
                    onSquareShapeShowroomClick = { viewModel.triggerAction(HomeAction.OnSquareShapeShowroomClick) },
                )
            }
        }
        LaunchedEffect(viewModel.effects) {
            viewModel.effects.collect { effects ->
                when (effects) {
                    HomeEffect.NavigateToCircleShapeShowroom ->
                        navHostController.navigate(CircleElementShowroomScreen.route)
                    HomeEffect.NavigateToSquareShapeShowroom ->
                        navHostController.navigate(SquareElementShowroomScreen.route)
                }
            }
        }
    }
}

@Composable
private fun HomeScreenContent(
    navHostController: NavHostController,
    onCircleShapeShowroomClick: () -> Unit,
    onSquareShapeShowroomClick: () -> Unit,
) {
    Column {
        Button(onClick = onSquareShapeShowroomClick) {
            Text("Go to square showroom")
        }
        Button(onClick = onCircleShapeShowroomClick) {
            Text("Go to circle showroom")
        }
        Button(onClick = { navHostController.navigate("shapeSlider") }) {
            Text("Go to shape slider showroom")
        }
    }
}
