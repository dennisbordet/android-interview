package tech.bam.interview.ds.sample

import tech.bam.interview.ds.sample.data.koinDataModule
import tech.bam.interview.ds.sample.domain.koinDomainModule
import tech.bam.interview.ds.sample.ui.koinUiModule
import org.koin.core.module.Module

val koinAppModules: List<Module> = listOf(
    koinDataModule,
    koinDomainModule,
    koinUiModule,
)
