package tech.bam.interview.ds.sample.ui.base

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface UiState
interface HasUiState<UI_STATE : UiState> {
    val uiState: StateFlow<UI_STATE>
}

interface UiAction
interface HasUiAction<UI_ACTION : UiAction> {
    fun triggerAction(uiAction: UI_ACTION)
}

interface UiEffect
interface HasUiEffect<UI_EFFECT : UiEffect> {
    val effects: Flow<UI_EFFECT>
}
