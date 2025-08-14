package com.aydogdy.coordinatedrawerapp.common.presentation

import com.aydogdy.coordinatedrawerapp.common.presentation.navigation.Screens
import com.github.terrakok.cicerone.Router
import moxy.MvpPresenter
import javax.inject.Inject

class MainActivityPresenter @Inject constructor(
    private val router: Router
): MvpPresenter<MainActivityView>(){

    override fun onFirstViewAttach() {
        super.onFirstViewAttach()
        router.newRootScreen(Screens.home())
    }

}