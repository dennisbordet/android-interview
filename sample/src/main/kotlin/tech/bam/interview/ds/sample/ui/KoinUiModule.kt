package tech.bam.interview.ds.sample.ui

import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import tech.bam.interview.ds.sample.ui.home.HomeViewModel

val koinUiModule = module {
    // Add UI injections here
    viewModel { HomeViewModel() }
}
