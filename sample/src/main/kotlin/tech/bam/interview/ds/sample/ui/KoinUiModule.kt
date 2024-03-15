package tech.bam.interview.ds.sample.ui

import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import tech.bam.interview.ds.sample.ui.home.HomeViewModel
import tech.bam.interview.ds.sample.ui.showroom.shape.circle.CircleElementShowroomViewModel
import tech.bam.interview.ds.sample.ui.showroom.shape.square.SquareElementShowroomViewModel

val koinUiModule = module {
    // Add UI injections here
    viewModel { HomeViewModel() }
    viewModel { SquareElementShowroomViewModel() }
    viewModel { CircleElementShowroomViewModel() }
}
