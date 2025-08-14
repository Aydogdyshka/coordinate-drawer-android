package com.aydogdy.coordinatedrawerapp.common.domain.usecase

import com.aydogdy.coordinatedrawerapp.common.domain.model.PointXY
import com.aydogdy.coordinatedrawerapp.common.domain.repo.PointsRepository
import io.reactivex.rxjava3.core.Single
import javax.inject.Inject

class GetPointsUseCase @Inject constructor(
    private val repo: PointsRepository
){
    operator fun invoke(count: Int): Single<List<PointXY>> = repo.getPoints(count).map {
        it.sortedBy { p -> p.x }
    }
}