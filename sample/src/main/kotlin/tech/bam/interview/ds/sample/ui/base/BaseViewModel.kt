package tech.bam.interview.ds.sample.ui.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

abstract class BaseViewModel<UI_STATE : UiState, UI_ACTION : UiAction, UI_EFFECT : UiEffect> :
    ViewModel(), HasUiState<UI_STATE>, HasUiAction<UI_ACTION>, HasUiEffect<UI_EFFECT> {
    private val mutex = Mutex()
    protected abstract suspend fun actionReducer(uiAction: UI_ACTION)
    override fun triggerAction(uiAction: UI_ACTION) {
        viewModelScope.launch {
            mutex.withLock {
                actionReducer(uiAction)
            }
        }
    }

    private val mutableEffects = MutableSharedFlow<UI_EFFECT>()
    override val effects = mutableEffects.asSharedFlow()
    protected fun triggerEffect(effect: UI_EFFECT) {
        viewModelScope.launch {
            mutableEffects.emit(effect)
        }
    }
}
