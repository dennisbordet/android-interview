package tech.bam.interview.ds.sample.ui.base

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.navigation.NavHostController

interface UiScreen<VM : ViewModel> {
    val route: String

    @Composable
    fun Content(navHostController: NavHostController, viewModel: VM)

    @Composable
    operator fun invoke(
        navHostController: NavHostController,
        viewModel: VM,
    ) = Content(navHostController, viewModel)

    infix fun <T> String.with(value: T) = this to value
    fun <T> String.replace(
        vararg args: Pair<String, T>,
    ): String = args.fold(this) { acc, (key, value) ->
        acc.replace("{$key}", value.toString())
    }
}
