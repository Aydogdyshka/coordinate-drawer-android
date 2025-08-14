package com.aydogdy.coordinatedrawerapp.common.di

import com.aydogdy.coordinatedrawerapp.common.data.repo.TestPointsRepository
import com.aydogdy.coordinatedrawerapp.common.domain.repo.PointsRepository
import com.aydogdy.coordinatedrawerapp.common.utils.ResourceProvider
import com.aydogdy.coordinatedrawerapp.common.utils.ResourceProviderImpl
import dagger.Binds
import dagger.Module
import javax.inject.Singleton

@Module
interface PresentersModule {
    @Binds fun bindRepo(testPointsRepository: TestPointsRepository): PointsRepository

    @Binds @Singleton fun bindResourceProvider(resourceProviderImpl: ResourceProviderImpl): ResourceProvider
}