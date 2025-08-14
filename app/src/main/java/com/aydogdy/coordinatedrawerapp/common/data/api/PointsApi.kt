package com.aydogdy.coordinatedrawerapp.common.data.api

import com.aydogdy.coordinatedrawerapp.common.data.model.ApiPointsResponse
import io.reactivex.rxjava3.core.Single
import retrofit2.http.GET
import retrofit2.http.Query

interface PointsApi {

    @GET("api/test/points")
    fun getPoints(@Query("count") count: Int): Single<ApiPointsResponse>

}