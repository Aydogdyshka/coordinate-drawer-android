package com.aydogdy.coordinatedrawerapp.common.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class PointXY(
    val x: Double,
    val y: Double
): Parcelable