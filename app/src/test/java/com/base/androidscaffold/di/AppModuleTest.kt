package com.base.androidscaffold.di

import android.app.Application
import com.base.androidscaffold.AppLevelViewModel
import com.base.androidscaffold.MainViewModel
import com.base.androidscaffold.data.CounterRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext
import org.koin.core.qualifier.named
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module

private class TestApplication : Application()

@OptIn(ExperimentalCoroutinesApi::class)
class AppModuleTest {
    @Test
    fun resolvesRepositoryAndViewModelsFromKoin() {
        startKoin {
            androidContext(TestApplication())
            modules(
                appModule,
                module {
                    factory<CoroutineDispatcher>(named(loadDispatcherQualifier)) {
                        UnconfinedTestDispatcher()
                    }
                },
            )
        }

        try {
            assertNotNull(GlobalContext.get().get<CounterRepository>())
            assertNotNull(GlobalContext.get().get<MainViewModel>())
            assertEquals(
                "TestApplication",
                GlobalContext.get().get<AppLevelViewModel>().uiState.value.applicationType,
            )
        } finally {
            stopKoin()
        }
    }
}

