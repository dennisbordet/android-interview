package tech.bam.interview.ds.sample.ui.home

import tech.bam.interview.ds.sample.ui.base.UiAction
import tech.bam.interview.ds.sample.ui.base.UiEffect
import tech.bam.interview.ds.sample.ui.base.UiState

sealed interface HomeState : UiState {
    data object Loading : HomeState
    data object Loaded : HomeState
}

sealed interface HomeAction : UiAction {
    data object OnCircleShapeShowroomClick : HomeAction
    data object OnSquareShapeShowroomClick : HomeAction
}

sealed interface HomeEffect : UiEffect {
    data object NavigateToCircleShapeShowroom : HomeEffect
    data object NavigateToSquareShapeShowroom : HomeEffect
}
