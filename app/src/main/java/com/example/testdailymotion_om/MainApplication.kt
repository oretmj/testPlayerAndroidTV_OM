package com.example.testdailymotion_om

import android.app.Application
import com.dailymotion.nativeplayer.android.sdk.Dailymotion

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        Dailymotion.initializeSdkManager(this)
    }
}