package tech.bam.interview.ds.sample.ui.showroom.shape.circle

import tech.bam.interview.ds.element.ShapeElement
import tech.bam.interview.ds.sample.ui.base.UiAction
import tech.bam.interview.ds.sample.ui.base.UiEffect
import tech.bam.interview.ds.sample.ui.base.UiState

data class CircleElementShowroomState(val circleElement: ShapeElement.Circle) : UiState

sealed interface CircleElementShowroomAction : UiAction {
    data object OnClick : CircleElementShowroomAction
    data class OnTextChanged(val newText: String) : CircleElementShowroomAction
    data object OnNavigateBack : CircleElementShowroomAction
}

sealed interface CircleElementShowroomEffect : UiEffect {
    data object NavigateBack : CircleElementShowroomEffect
}
