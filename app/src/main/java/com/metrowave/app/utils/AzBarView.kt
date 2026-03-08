package com.metrowave.app.utils

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View

class AzBarView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : View(context, attrs) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color     = Color.argb(100, 255, 255, 255)
        textSize  = 22f
        textAlign = Paint.Align.CENTER
    }

    private var letters: List<Char> = emptyList()
    private var listener: ((Char) -> Unit)? = null

    fun setLetters(chars: List<Char>) { letters = chars; invalidate() }
    fun setOnLetterSelectedListener(l: (Char) -> Unit) { listener = l }

    override fun onDraw(canvas: Canvas) {
        if (letters.isEmpty()) return
        val cellH = height.toFloat() / letters.size
        val cx    = width / 2f
        letters.forEachIndexed { i, ch ->
            val cy = i * cellH + cellH / 2f + paint.textSize / 3f
            canvas.drawText(ch.toString(), cx, cy, paint)
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (letters.isEmpty()) return false
        when (event.action) {
            MotionEvent.ACTION_DOWN, MotionEvent.ACTION_MOVE -> {
                val cellH = height.toFloat() / letters.size
                val idx   = (event.y / cellH).toInt().coerceIn(0, letters.size - 1)
                listener?.invoke(letters[idx])
                return true
            }
        }
        return super.onTouchEvent(event)
    }
}
