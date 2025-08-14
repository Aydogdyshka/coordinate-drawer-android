package com.aydogdy.coordinatedrawerapp.main.presentation

import com.aydogdy.coordinatedrawerapp.common.domain.model.PointXY
import moxy.MvpView
import moxy.viewstate.strategy.AddToEndSingleStrategy
import moxy.viewstate.strategy.OneExecutionStateStrategy
import moxy.viewstate.strategy.StateStrategyType

interface MainView: MvpView {
    @StateStrategyType(AddToEndSingleStrategy::class)
    fun showLoading(show: Boolean)

    @StateStrategyType(OneExecutionStateStrategy::class)
    fun showError(message: String)

    @StateStrategyType(OneExecutionStateStrategy::class)
    fun openPoints(list: ArrayList<PointXY>)
}