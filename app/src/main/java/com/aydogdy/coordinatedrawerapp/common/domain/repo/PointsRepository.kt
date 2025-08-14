package com.aydogdy.coordinatedrawerapp.common.domain.repo

import com.aydogdy.coordinatedrawerapp.common.domain.model.PointXY
import io.reactivex.rxjava3.core.Single

interface PointsRepository {
    fun getPoints(count: Int): Single<List<PointXY>>
}