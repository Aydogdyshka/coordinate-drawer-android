package com.aydogdy.coordinatedrawerapp.points.presentation

import com.aydogdy.coordinatedrawerapp.common.domain.model.PointXY
import moxy.MvpView
import moxy.viewstate.strategy.AddToEndSingleStrategy
import moxy.viewstate.strategy.OneExecutionStateStrategy
import moxy.viewstate.strategy.StateStrategyType

interface PointsView : MvpView {
    @StateStrategyType(AddToEndSingleStrategy::class)
    fun showPoints(list: List<PointXY>)
    @StateStrategyType(AddToEndSingleStrategy::class)
    fun applySmooth(smooth: Boolean)
    @StateStrategyType(OneExecutionStateStrategy::class)
    fun notifySaved(path: String)
    @StateStrategyType(OneExecutionStateStrategy::class)
    fun showError(message: String)
    @StateStrategyType(OneExecutionStateStrategy::class)
    fun recenter()
}