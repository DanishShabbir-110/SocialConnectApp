package com.danish.socialconnectapp

import android.app.Application
import com.danish.di.appModules
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class SocialConnectApp: Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@SocialConnectApp)
            modules(appModules)
        }
    }
}