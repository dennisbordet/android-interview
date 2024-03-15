package tech.bam.interview.ds.sample.ui.showroom.shape.circle

import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import tech.bam.interview.ds.element.ShapeElement
import tech.bam.interview.ds.sample.ui.base.BaseViewModel

class CircleElementShowroomViewModel : BaseViewModel<CircleElementShowroomState, CircleElementShowroomAction, CircleElementShowroomEffect>() {

    private val mutableTextState = MutableStateFlow(
        ShapeElement.Circle("Circle"),
    )

    override val uiState: StateFlow<CircleElementShowroomState> = mutableTextState.map {
        CircleElementShowroomState(it)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Lazily,
        initialValue = CircleElementShowroomState(mutableTextState.value),
    )

    override suspend fun actionReducer(uiAction: CircleElementShowroomAction) {
        when (uiAction) {
            is CircleElementShowroomAction.OnClick -> { /* No-op */ }
            is CircleElementShowroomAction.OnTextChanged -> mutableTextState.update { circleElement ->
                circleElement.copy(name = uiAction.newText)
            }
            CircleElementShowroomAction.OnNavigateBack -> triggerEffect(CircleElementShowroomEffect.NavigateBack)
        }
    }

}
