package com.example.canastaapp

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class CanastaApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@CanastaApp)
            modules(
                KoinAppModule.netWorking,
                KoinAppModule.dataModule,
                KoinAppModule.viewModelModule
            )
        }
    }
}