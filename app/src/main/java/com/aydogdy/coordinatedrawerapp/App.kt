package com.aydogdy.coordinatedrawerapp

import android.app.Application
import com.aydogdy.coordinatedrawerapp.common.di.AppComponent
import com.aydogdy.coordinatedrawerapp.common.di.AppModule
import com.aydogdy.coordinatedrawerapp.common.di.DaggerAppComponent

class App: Application() {

    companion object { lateinit var appComponent: AppComponent }

    override fun onCreate() {
        super.onCreate()
        appComponent = DaggerAppComponent.builder()
            .appModule(AppModule(this))
            .build()
    }
}