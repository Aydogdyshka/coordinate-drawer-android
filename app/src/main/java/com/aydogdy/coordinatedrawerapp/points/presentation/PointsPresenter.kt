package com.aydogdy.coordinatedrawerapp.points.presentation

import com.aydogdy.coordinatedrawerapp.common.domain.model.PointXY
import moxy.InjectViewState
import moxy.MvpPresenter
import javax.inject.Inject

@InjectViewState
class PointsPresenter @Inject constructor() : MvpPresenter<PointsView>() {
    private var smooth = false
    private var points: List<PointXY> = emptyList()

    fun recenter(){
        if (points.isNotEmpty()) {
            viewState.recenter()
        }
    }

    fun setData(list: List<PointXY>) {
        points = list
        viewState.showPoints(points)
    }

    fun onSmoothChanged(v: Boolean) {
        smooth = v
        viewState.applySmooth(smooth)
    }
}