package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.MaritimeTheme
import kotlin.math.sin

@Composable
fun NauticalChartSurface(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    val palette = MaritimeTheme.palette
    val transition = rememberInfiniteTransition(label = "nautical_rose_spin")
    val slowAngle by transition.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 16000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "rose_angle",
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(palette.background),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val step = 72.dp.toPx()

            // Latitude / longitude chart grid
            var x = 0f
            while (x <= w) {
                drawLine(
                    color = palette.chartGrid,
                    start = Offset(x, 0f),
                    end = Offset(x, h),
                    strokeWidth = 1f,
                )
                x += step
            }
            var y = 0f
            while (y <= h) {
                drawLine(
                    color = palette.chartGrid,
                    start = Offset(0f, y),
                    end = Offset(w, y),
                    strokeWidth = 1f,
                )
                y += step
            }

            // Gentle ocean wave swells across bottom third
            val waveColor = palette.sea.copy(alpha = if (palette.isDark) 0.055f else 0.045f)
            listOf(0.72f, 0.82f, 0.90f).forEachIndexed { idx, ratio ->
                val baseY = h * ratio
                val wavePath = Path().apply {
                    moveTo(0f, baseY)
                    val amp = 10.dp.toPx() + idx * 3f
                    val segments = 28
                    for (i in 1..segments) {
                        val px = w * (i / segments.toFloat())
                        val py = baseY + sin(i * 0.65f + idx) * amp
                        lineTo(px, py)
                    }
                }
                drawPath(
                    path = wavePath,
                    color = waveColor,
                    style = Stroke(width = 1.6.dp.toPx()),
                )
            }

            // Dotted nautical course & waypoints
            val routePath = Path().apply {
                moveTo(w * 0.12f, h * 0.78f)
                cubicTo(
                    w * 0.36f, h * 0.64f,
                    w * 0.62f, h * 0.42f,
                    w * 0.86f, h * 0.24f,
                )
            }
            drawPath(
                path = routePath,
                color = palette.chartAccent,
                style = Stroke(
                    width = 1.4.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 10f), 0f),
                ),
            )
            val wp1 = Offset(w * 0.12f, h * 0.78f)
            val wp2 = Offset(w * 0.50f, h * 0.52f)
            val wp3 = Offset(w * 0.86f, h * 0.24f)
            listOf(wp1, wp2, wp3).forEach { pt ->
                drawCircle(color = palette.brass.copy(alpha = 0.22f), radius = 4.dp.toPx(), center = pt)
                drawCircle(
                    color = palette.brass.copy(alpha = 0.30f),
                    radius = 9.dp.toPx(),
                    center = pt,
                    style = Stroke(width = 1.dp.toPx()),
                )
            }
        }

        // Translucent compass rose watermark in lower corner
        Image(
            painter = painterResource(id = R.drawable.compass_rose),
            contentDescription = null,
            colorFilter = ColorFilter.tint(palette.sea),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = 76.dp, y = 76.dp)
                .size(260.dp)
                .rotate(slowAngle)
                .alpha(if (palette.isDark) 0.08f else 0.07f),
        )

        content()
    }
}
