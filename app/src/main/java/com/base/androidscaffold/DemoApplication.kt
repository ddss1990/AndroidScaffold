package com.base.androidscaffold

import android.app.Application
import com.base.androidscaffold.data.CounterRepository
import com.base.androidscaffold.data.FeaturedPostRepository
import com.base.androidscaffold.data.RemotePostRepository
import com.base.androidscaffold.network.createJsonPlaceholderService

class DemoApplication : Application() {
    val appContainer: AppContainer by lazy {
        AppContainer(
            counterRepository = CounterRepository(
                title = "Factory + Repository parameter",
                step = 2,
            ),
            featuredPostRepository = RemotePostRepository(
                service = createJsonPlaceholderService(),
            ),
        )
    }
}

data class AppContainer(
    val counterRepository: CounterRepository,
    val featuredPostRepository: FeaturedPostRepository,
)
