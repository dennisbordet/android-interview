package tech.bam.interview.ds.sample.ui.home

import tech.bam.interview.ds.sample.ui.base.UiAction
import tech.bam.interview.ds.sample.ui.base.UiEffect
import tech.bam.interview.ds.sample.ui.base.UiState

sealed interface HomeAction : UiAction

sealed interface HomeEffect : UiEffect

sealed interface HomeState : UiState {
    data object Loading : HomeState
    data object Loaded : HomeState
}
