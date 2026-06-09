package com.base.androidscaffold.di

import com.base.androidscaffold.data.CounterRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
	@Provides
	@Singleton
	fun provideCounterRepository(): CounterRepository {
		return CounterRepository(
			title = "Factory + Repository parameter",
			step = 2,
		)
	}

	@Provides
	@MainDispatcher
	fun provideMainDispatcher(): CoroutineDispatcher = Dispatchers.Main.immediate
}

