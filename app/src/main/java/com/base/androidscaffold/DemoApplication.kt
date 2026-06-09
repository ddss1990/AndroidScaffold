package com.base.androidscaffold

import android.app.Application
import com.base.androidscaffold.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class DemoApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@DemoApplication)
            modules(appModule)
        }
    }
}
