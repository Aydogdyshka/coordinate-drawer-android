package com.aydogdy.coordinatedrawerapp.common.utils

import com.aydogdy.coordinatedrawerapp.common.domain.model.PointXY

// utils/MathCurves.kt
object MathCurves {
    /**
     * Генерация кубических Безье по Catmull-Rom
     */
    fun catmullRomToBezier(
        pts: List<PointXY>,
        emit: (sx: Double, sy: Double, c1x: Double, c1y: Double, c2x: Double, c2y: Double, ex: Double, ey: Double) -> Unit
    ) {
        for (i in 0 until pts.size - 1) {
            val p0 = if (i == 0) pts[i] else pts[i - 1]
            val p1 = pts[i]
            val p2 = pts[i + 1]
            val p3 = if (i + 2 < pts.size) pts[i + 2] else pts[i + 1]
            val sx = p1.x; val sy = p1.y
            val ex = p2.x; val ey = p2.y
            val c1x = sx + (p2.x - p0.x) / 6.0
            val c1y = sy + (p2.y - p0.y) / 6.0
            val c2x = ex - (p3.x - p1.x) / 6.0
            val c2y = ey - (p3.y - p1.y) / 6.0
            emit(sx, sy, c1x, c1y, c2x, c2y, ex, ey)
        }
    }
}
