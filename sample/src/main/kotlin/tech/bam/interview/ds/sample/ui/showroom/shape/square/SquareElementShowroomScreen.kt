package tech.bam.interview.ds.sample.ui.showroom.shape.square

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

object SquareElementShowroomScreen : UiScreen<SquareElementShowroomViewModel> {
    override val route: String = "showroom/shape/square"

    @Composable
    override fun Content(navHostController: NavHostController, viewModel: SquareElementShowroomViewModel) {
        val uiState by viewModel.uiState.collectAsState()
        Box(
            modifier = Modifier
                .background(color = DSTheme.colors.background.primary)
                .fillMaxSize()
                .statusBarsPadding(),
        ) {
            SquareElementShowroom(
                squareElement = uiState.squareElement,
                onTextChanged = { viewModel.triggerAction(SquareElementShowroomAction.OnTextChanged(it)) },
                onClick = { viewModel.triggerAction(SquareElementShowroomAction.OnClick) },
                onBack = { viewModel.triggerAction(SquareElementShowroomAction.OnNavigateBack) },
            )
        }
        LaunchedEffect(viewModel.effects) {
            viewModel.effects.collect {
                when (it) {
                    SquareElementShowroomEffect.NavigateBack -> navHostController.popBackStack()
                }
            }
        }
    }
}
