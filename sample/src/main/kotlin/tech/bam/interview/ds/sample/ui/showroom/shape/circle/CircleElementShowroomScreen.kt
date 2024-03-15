package tech.bam.interview.ds.sample.ui.showroom.shape.circle

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import tech.bam.interview.ds.sample.ui.base.UiScreen
import tech.bam.interview.ds.theme.DSTheme

object CircleElementShowroomScreen : UiScreen<CircleElementShowroomViewModel> {
    override val route: String = "showroom/shape/circle"

    @Composable
    override fun Content(navHostController: NavHostController, viewModel: CircleElementShowroomViewModel) {
        val uiState by viewModel.uiState.collectAsState()
        Box(
            modifier = Modifier
                .background(color = DSTheme.colors.background.primary)
                .fillMaxSize()
                .statusBarsPadding(),
        ) {
            CircleElementShowroom(
                circleElement = uiState.circleElement,
                onTextChanged = { viewModel.triggerAction(CircleElementShowroomAction.OnTextChanged(it)) },
                onClick = { viewModel.triggerAction(CircleElementShowroomAction.OnClick) },
                onBack = { viewModel.triggerAction(CircleElementShowroomAction.OnNavigateBack) },
            )
        }
        LaunchedEffect(viewModel.effects) {
            viewModel.effects.collect {
                when (it) {
                    CircleElementShowroomEffect.NavigateBack -> navHostController.popBackStack()
                }
            }
        }
    }
}
