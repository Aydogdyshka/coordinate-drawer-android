package com.aydogdy.coordinatedrawerapp.common.utils

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.core.Scheduler
import io.reactivex.rxjava3.schedulers.Schedulers
import javax.inject.Inject

class RxSchedulers @Inject constructor() {
    val io: Scheduler = Schedulers.io()
    val main: Scheduler = AndroidSchedulers.mainThread()
}