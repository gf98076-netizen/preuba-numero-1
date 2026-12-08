package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.model.FlagType
import com.example.ui.theme.SignalBlue
import com.example.ui.theme.SignalRed
import com.example.ui.theme.SignalYellow

@Composable
fun SignalFlag(
    flagType: FlagType,
    contentDesc: String,
    modifier: Modifier = Modifier,
    width: Dp = 66.dp,
    height: Dp = 44.dp,
) {
    Canvas(
        modifier = modifier
            .size(width = width, height = height)
            .semantics { contentDescription = contentDesc },
    ) {
        val w = size.width
        val h = size.height
        val strokeColor = Color.Black.copy(alpha = 0.35f)
        val strokeWidth = 1.2.dp.toPx()

        when (flagType) {
            FlagType.ALFA -> {
                // White left half
                drawRect(color = Color.White, topLeft = Offset.Zero, size = Size(w * 0.5f, h))
                // Blue right swallowtail half
                val bluePath = Path().apply {
                    moveTo(w * 0.5f, 0f)
                    lineTo(w, 0f)
                    lineTo(w * 0.73f, h * 0.5f)
                    lineTo(w, h)
                    lineTo(w * 0.5f, h)
                    close()
                }
                drawPath(path = bluePath, color = SignalBlue)
                val outline = Path().apply {
                    moveTo(0f, 0f)
                    lineTo(w, 0f)
                    lineTo(w * 0.73f, h * 0.5f)
                    lineTo(w, h)
                    lineTo(0f, h)
                    close()
                }
                drawPath(path = outline, color = strokeColor, style = Stroke(width = strokeWidth))
            }

            FlagType.BRAVO -> {
                val redPath = Path().apply {
                    moveTo(0f, 0f)
                    lineTo(w, 0f)
                    lineTo(w * 0.73f, h * 0.5f)
                    lineTo(w, h)
                    lineTo(0f, h)
                    close()
                }
                drawPath(path = redPath, color = SignalRed)
                drawPath(path = redPath, color = strokeColor, style = Stroke(width = strokeWidth))
            }

            FlagType.DELTA -> {
                drawRect(color = SignalYellow, topLeft = Offset.Zero, size = Size(w, h))
                drawRect(color = SignalBlue, topLeft = Offset(0f, h * 0.25f), size = Size(w, h * 0.5f))
                drawRect(color = strokeColor, topLeft = Offset.Zero, size = Size(w, h), style = Stroke(width = strokeWidth))
            }

            FlagType.ECO -> {
                drawRect(color = SignalBlue, topLeft = Offset.Zero, size = Size(w, h * 0.5f))
                drawRect(color = SignalRed, topLeft = Offset(0f, h * 0.5f), size = Size(w, h * 0.5f))
                drawRect(color = strokeColor, topLeft = Offset.Zero, size = Size(w, h), style = Stroke(width = strokeWidth))
            }

            FlagType.FOXTROT -> {
                drawRect(color = Color.White, topLeft = Offset.Zero, size = Size(w, h))
                val diamond = Path().apply {
                    moveTo(w * 0.5f, 0f)
                    lineTo(w, h * 0.5f)
                    lineTo(w * 0.5f, h)
                    lineTo(0f, h * 0.5f)
                    close()
                }
                drawPath(path = diamond, color = SignalRed)
                drawRect(color = strokeColor, topLeft = Offset.Zero, size = Size(w, h), style = Stroke(width = strokeWidth))
            }
        }
    }
}
