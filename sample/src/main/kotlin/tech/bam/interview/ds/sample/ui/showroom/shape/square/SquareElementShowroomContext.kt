package tech.bam.interview.ds.sample.ui.showroom.shape.square

import tech.bam.interview.ds.element.ShapeElement
import tech.bam.interview.ds.sample.ui.base.UiAction
import tech.bam.interview.ds.sample.ui.base.UiEffect
import tech.bam.interview.ds.sample.ui.base.UiState

data class SquareElementShowroomState(val squareElement: ShapeElement.Square) : UiState

sealed interface SquareElementShowroomAction : UiAction {
    data object OnClick : SquareElementShowroomAction
    data class OnTextChanged(val newText: String) : SquareElementShowroomAction
    data object OnNavigateBack : SquareElementShowroomAction
}

sealed interface SquareElementShowroomEffect : UiEffect {
    data object NavigateBack : SquareElementShowroomEffect
}
