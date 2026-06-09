package com.base.androidscaffold.di

import com.base.androidscaffold.AppLevelViewModel
import com.base.androidscaffold.MainViewModel
import com.base.androidscaffold.data.CounterRepository
import kotlinx.coroutines.Dispatchers
import org.koin.android.ext.koin.androidApplication
import org.koin.core.module.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module

const val loadDispatcherQualifier = "loadDispatcher"

val appModule = module {
    single {
        CounterRepository(
            title = "Koin + Repository injection",
            step = 2,
        )
    }
    factory(named(loadDispatcherQualifier)) { Dispatchers.Main.immediate }
    viewModel {
        MainViewModel(
            repository = get(),
            loadDispatcher = get(named(loadDispatcherQualifier)),
        )
    }
    viewModel {
        AppLevelViewModel(application = androidApplication())
    }
}
