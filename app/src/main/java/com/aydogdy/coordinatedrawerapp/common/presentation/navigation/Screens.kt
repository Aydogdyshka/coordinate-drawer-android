package com.aydogdy.coordinatedrawerapp.common.presentation.navigation

import com.aydogdy.coordinatedrawerapp.common.domain.model.PointXY
import com.aydogdy.coordinatedrawerapp.main.presentation.MainFragment
import com.aydogdy.coordinatedrawerapp.points.presentation.PointsFragment
import com.github.terrakok.cicerone.androidx.FragmentScreen

object Screens {
    fun home() = FragmentScreen { MainFragment() }
    fun points(list: ArrayList<PointXY>) = FragmentScreen { PointsFragment.newInstance(list) }
}