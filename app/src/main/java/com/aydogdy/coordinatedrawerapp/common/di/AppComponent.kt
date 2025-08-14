package com.aydogdy.coordinatedrawerapp.common.di

import com.aydogdy.coordinatedrawerapp.App
import com.aydogdy.coordinatedrawerapp.common.presentation.MainActivity
import com.aydogdy.coordinatedrawerapp.common.data.di.NetworkModule
import com.aydogdy.coordinatedrawerapp.main.presentation.MainFragment
import com.aydogdy.coordinatedrawerapp.points.presentation.PointsFragment
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(
    modules = [
        AppModule::class,
        NetworkModule::class,
        NavigationModule::class,
        PresentersModule::class
    ]
)
interface AppComponent {
    fun inject(a: App)
    fun inject(a: MainActivity)
    fun inject(p: PointsFragment)
    fun inject(m: MainFragment)
}