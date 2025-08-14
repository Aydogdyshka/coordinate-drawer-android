package com.aydogdy.coordinatedrawerapp.common.presentation.widgets

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.util.AttributeSet
import android.view.GestureDetector
import android.view.MotionEvent
import android.view.ScaleGestureDetector
import android.view.View
import com.aydogdy.coordinatedrawerapp.common.domain.model.PointXY
import androidx.core.graphics.withSave
import androidx.core.graphics.createBitmap
import com.aydogdy.coordinatedrawerapp.common.utils.MathCurves

// presentation/widgets/GraphView.kt
class GraphView @JvmOverloads constructor(
    ctx: Context,
    attrs: AttributeSet? = null
) : View(ctx, attrs) {

    private var points: List<PointXY> = emptyList()
    private val path = Path()

    private val paintLine = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE; strokeWidth = 4f
    }

    private val paintPoint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL; strokeWidth = 6f
    }

    private val paintAxes = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE; strokeWidth = 2f
        textSize = 32f
    }

    private val paintText = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL; strokeWidth = 6f; color = android.graphics.Color.BLUE
        textSize = 32f
    }

    private var smooth = false
    private var scale = 1f
    private var offsetX = 0f
    private var offsetY = 0f

    private val scaleDetector = ScaleGestureDetector(ctx, object : ScaleGestureDetector.SimpleOnScaleGestureListener() {
        override fun onScale(detector: ScaleGestureDetector): Boolean {
            scale = (scale * detector.scaleFactor).coerceIn(0.5f, 5f)
            invalidate(); return true
        }
    })
    private val gestureDetector = GestureDetector(ctx, object : GestureDetector.SimpleOnGestureListener() {
        override fun onScroll(e1: MotionEvent?, e2: MotionEvent, dx: Float, dy: Float): Boolean {
            offsetX -= dx; offsetY -= dy; invalidate(); return true
        }
        override fun onDoubleTap(e: MotionEvent): Boolean {
            scale = 1f; offsetX = 0f; offsetY = 0f; invalidate(); return true
        }
    })

    fun setPoints(list: List<PointXY>) {
        points = list
        buildPath()
        invalidate()
    }

    fun setSmoothEnabled(value: Boolean) {
        smooth = value
        buildPath()
        invalidate()
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        val handled = scaleDetector.onTouchEvent(event)
        return gestureDetector.onTouchEvent(event) || handled || super.onTouchEvent(event)
    }

    override fun onDraw(c: Canvas) {
        super.onDraw(c)
        c.withSave {
            // оси
            drawLine(0f, height - 1f, width.toFloat(), height - 1f, paintAxes)
            drawLine(1f, 0f, 1f, height.toFloat(), paintAxes)

            // подписи осей
            drawText("X", width - 20f, height - 10f, paintAxes) // X-axis label
            drawText("Y", 10f, 20f, paintAxes) // Y-axis label

            // трансформации
            translate(offsetX, offsetY)
            scale(scale, scale)

            // линии
            if (points.size >= 2) drawPath(path, paintLine)
            // точки
            points.forEach { (x, y) ->
                val px = mapX(x);
                val py = mapY(y)
                drawCircle(px, py, 5f, paintPoint)
                drawText("(${x}, ${y})", px + 10f, py, paintText)
            }
        }
    }

    private fun buildPath() {
        path.reset()
        if (points.isEmpty()) return
        if (!smooth || points.size < 3) {
            points.forEachIndexed { i, p ->
                val px = mapX(p.x); val py = mapY(p.y)
                if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
            }
        } else {
            // Catmull-Rom -> Bezier
            MathCurves.catmullRomToBezier(points) { x, y, m1x, m1y, m2x, m2y, ex, ey ->
                val sx = mapX(x); val sy = mapY(y)
                val c1x = mapX(m1x); val c1y = mapY(m1y)
                val c2x = mapX(m2x); val c2y = mapY(m2y)
                val exx = mapX(ex); val eyy = mapY(ey)
                if (path.isEmpty) path.moveTo(sx, sy)
                path.cubicTo(c1x, c1y, c2x, c2y, exx, eyy)
            }
        }
    }

    // Простое линейное отображение в координаты канвы (авто-масштаб по данным)
    private val bbox: RectF get() {
        val xs = points.map { it.x }; val ys = points.map { it.y }
        val minX = xs.minOrNull() ?: 0.0; val maxX = xs.maxOrNull() ?: 1.0
        val minY = ys.minOrNull() ?: 0.0; val maxY = ys.maxOrNull() ?: 1.0
        return RectF(minX.toFloat(), minY.toFloat(), maxX.toFloat(), maxY.toFloat())
    }
    private fun mapX(x: Double): Float = ((x - bbox.left) / (bbox.width().takeIf { it != 0f } ?: 1f) * (width - 32) + 16).toFloat()
    private fun mapY(y: Double): Float {
        val h = height - 32
        val t = (y - bbox.top) / (bbox.height().takeIf { it != 0f } ?: 1f)
        return (h - t * h + 16).toFloat()
    }

    fun exportBitmap(): Bitmap {
        val bmp = createBitmap(width, height)
        val c = Canvas(bmp)
        draw(c)
        return bmp
    }

    fun recenter() {
        scale = 1f
        offsetX = 0f
        offsetY = 0f
        invalidate()
    }
}
