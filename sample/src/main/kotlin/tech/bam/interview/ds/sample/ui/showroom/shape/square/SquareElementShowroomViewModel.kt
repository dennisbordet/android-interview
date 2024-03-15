package tech.bam.interview.ds.sample.ui.showroom.shape.square

import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import tech.bam.interview.ds.element.ShapeElement
import tech.bam.interview.ds.sample.ui.base.BaseViewModel

class SquareElementShowroomViewModel : BaseViewModel<SquareElementShowroomState, SquareElementShowroomAction, SquareElementShowroomEffect>() {

    private val mutableTextState = MutableStateFlow(
        ShapeElement.Square("Square"),
    )

    override val uiState: StateFlow<SquareElementShowroomState> = mutableTextState.map {
        SquareElementShowroomState(it)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Lazily,
        initialValue = SquareElementShowroomState(mutableTextState.value),
    )

    override suspend fun actionReducer(uiAction: SquareElementShowroomAction) {
        when (uiAction) {
            is SquareElementShowroomAction.OnClick -> { /* No-op */ }
            is SquareElementShowroomAction.OnTextChanged -> mutableTextState.update { circleElement ->
                circleElement.copy(name = uiAction.newText)
            }
            SquareElementShowroomAction.OnNavigateBack -> triggerEffect(SquareElementShowroomEffect.NavigateBack)
        }
    }

}
