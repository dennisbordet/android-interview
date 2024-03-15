package tech.bam.interview.ds.sample.ui.home

import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import tech.bam.interview.ds.sample.ui.base.BaseViewModel

class HomeViewModel : BaseViewModel<HomeState, HomeAction, HomeEffect>() {
    private var mutableState = MutableStateFlow<HomeState>(HomeState.Loading)
    override val uiState: StateFlow<HomeState> = mutableState.asStateFlow()

    init {
        viewModelScope.launch {
            delay(2000)
            mutableState.value = HomeState.Loaded
        }
    }

    override suspend fun actionReducer(uiAction: HomeAction) {
        when (uiAction) {
            HomeAction.OnCircleShapeShowroomClick -> triggerEffect(HomeEffect.NavigateToCircleShapeShowroom)
            HomeAction.OnSquareShapeShowroomClick -> triggerEffect(HomeEffect.NavigateToSquareShapeShowroom)
        }
    }
}
