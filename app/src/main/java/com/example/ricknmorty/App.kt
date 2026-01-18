package com.example.ricknmorty

import android.app.Application
import com.example.ricknmorty.data.di.dataModule
import com.example.ricknmorty.data.di.domainModule

import com.example.ricknmorty.data.di.presentationModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger(Level.DEBUG)
            androidContext(this@App)
            modules(dataModule, domainModule, presentationModule)

        }
    }
}
