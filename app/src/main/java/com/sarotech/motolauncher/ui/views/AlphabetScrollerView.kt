package com.sarotech.motolauncher.ui.views

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View

class AlphabetScrollerView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val letters = ('A'..'Z').toList()
    private var activeIndex = -1

    var textColorNormal: Int = Color.parseColor("#94A3B8")
        set(value) {
            field = value
            invalidate()
        }

    var textColorActive: Int = Color.parseColor("#60A5FA")
        set(value) {
            field = value
            invalidate()
        }

    var onLetterSelected: ((Char) -> Unit)? = null
    var onTouchStateChanged: ((Boolean) -> Unit)? = null

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val availH = (height - paddingTop - paddingBottom).toFloat()
        if (availH <= 0f) return
        val step = availH / letters.size
        val cx = width / 2f
        val textSizePx = (step * 0.62f).coerceIn(18f, 30f)

        letters.forEachIndexed { idx, ch ->
            val isAct = idx == activeIndex
            paint.color = if (isAct) textColorActive else textColorNormal
            paint.textSize = if (isAct) textSizePx * 1.25f else textSizePx
            val fm = paint.fontMetrics
            val cy = paddingTop + step * idx + step / 2f
            val baseline = cy - (fm.ascent + fm.descent) / 2f
            canvas.drawText(ch.toString(), cx, baseline, paint)
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        val availH = (height - paddingTop - paddingBottom).toFloat().coerceAtLeast(1f)
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN, MotionEvent.ACTION_MOVE -> {
                parent?.requestDisallowInterceptTouchEvent(true)
                val relY = (event.y - paddingTop).coerceIn(0f, availH - 1f)
                val idx = ((relY / availH) * letters.size).toInt().coerceIn(0, letters.lastIndex)
                if (idx != activeIndex) {
                    activeIndex = idx
                    invalidate()
                    onLetterSelected?.invoke(letters[idx])
                }
                if (event.actionMasked == MotionEvent.ACTION_DOWN) {
                    onTouchStateChanged?.invoke(true)
                }
                return true
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                activeIndex = -1
                invalidate()
                onTouchStateChanged?.invoke(false)
                return true
            }
        }
        return super.onTouchEvent(event)
    }
}
