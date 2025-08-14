package com.aydogdy.coordinatedrawerapp.main.presentation

import com.aydogdy.coordinatedrawerapp.R
import com.aydogdy.coordinatedrawerapp.common.domain.model.PointXY
import com.aydogdy.coordinatedrawerapp.common.domain.usecase.GetPointsUseCase
import com.aydogdy.coordinatedrawerapp.common.presentation.navigation.Screens
import com.aydogdy.coordinatedrawerapp.common.utils.ErrorMapper
import com.aydogdy.coordinatedrawerapp.common.utils.ResourceProvider
import com.aydogdy.coordinatedrawerapp.common.utils.RxSchedulers
import com.github.terrakok.cicerone.Router
import io.reactivex.rxjava3.disposables.CompositeDisposable
import moxy.MvpPresenter
import javax.inject.Inject

class MainPresenter @Inject constructor(
    private val getPoints: GetPointsUseCase,
    private val router: Router,
    private val schedulers: RxSchedulers,
    private val resourceProvider: ResourceProvider
): MvpPresenter<MainView>() {

    private val d = CompositeDisposable()

    fun onGoClicked(raw: String) {
        val n = raw.toIntOrNull()
        if (n == null || n <= 0) {
            viewState.showError(
                resourceProvider.getString(R.string.enter_positive_number)
            )
            return
        }
        viewState.showLoading(true)
        d.add(
            getPoints(n)
                .subscribeOn(schedulers.io)
                .observeOn(schedulers.main)
                .doFinally { viewState.showLoading(false) }
                .subscribe({ list ->
                    viewState.openPoints(ArrayList(list))
                }, { e ->
                    viewState.showError(ErrorMapper.map(e, resourceProvider))
                })
        )
    }

    fun toList(list: ArrayList<PointXY>) {
        router.navigateTo(Screens.points(list))
    }

    override fun onDestroy() { d.clear() }
}