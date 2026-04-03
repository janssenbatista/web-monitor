package dev.janssenbatista.webmonitor.ui

import android.app.Application
import dev.janssenbatista.webmonitor.data.local.di.appModule
import dev.janssenbatista.webmonitor.data.remote.di.networkModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin
import org.koin.core.logger.Level

class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MyApplication)
            androidLogger(Level.ERROR)
            modules(appModule, networkModule)
        }

    }
}