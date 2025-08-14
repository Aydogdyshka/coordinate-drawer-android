package com.aydogdy.coordinatedrawerapp.common.data.repo

import com.aydogdy.coordinatedrawerapp.common.data.api.PointsApi
import com.aydogdy.coordinatedrawerapp.common.domain.model.PointXY
import com.aydogdy.coordinatedrawerapp.common.domain.repo.PointsRepository
import io.reactivex.rxjava3.core.Single
import javax.inject.Inject

//We could use mapper of course
class TestPointsRepository @Inject constructor(
    private val api: PointsApi
): PointsRepository {

    override fun getPoints(count: Int): Single<List<PointXY>> {
       return api.getPoints(count)
            .map { resp -> resp.points.map { PointXY(it.x, it.y) } }
    }

}