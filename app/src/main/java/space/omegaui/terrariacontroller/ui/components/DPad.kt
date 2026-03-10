package space.omegaui.terrariacontroller.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.input.pointer.PointerId
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

@Composable
fun DPad(
    modifier: Modifier = Modifier,
    size: Dp = 160.dp,
    baseColor: Color = Color(0xFF2A2A2A),
    arrowColor: Color = Color(0xFF555555),
    activeColor: Color = Color(0xFF2196F3),
    onDirectionChanged: (rawX: Float, rawY: Float) -> Unit
) {
    var activeDirection by remember { mutableStateOf(-1) }
    var activePointerId by remember { mutableStateOf<PointerId?>(null) }

    // Sectors: 0=Right, 1=UpRight, 2=Up, 3=UpLeft, 4=Left, 5=DownLeft, 6=Down, 7=DownRight
    val directionVectors = remember {
        arrayOf(
            1f to 0f,
            0.707f to -0.707f,
            0f to -1f,
            -0.707f to -0.707f,
            -1f to 0f,
            -0.707f to 0.707f,
            0f to 1f,
            0.707f to 0.707f
        )
    }

    Canvas(
        modifier = modifier
            .size(size)
            .pointerInput(Unit) {
                awaitPointerEventScope {
                    while (true) {
                        val event = awaitPointerEvent()
                        val center = Offset(this.size.width / 2f, this.size.height / 2f)
                        val deadZone = this.size.width / 2f * 0.2f

                        for (change in event.changes) {
                            if (activePointerId == null && change.pressed) {
                                activePointerId = change.id
                            }

                            if (change.id == activePointerId) {
                                if (change.pressed) {
                                    val delta = change.position - center
                                    val dist = sqrt(delta.x * delta.x + delta.y * delta.y)

                                    if (dist < deadZone) {
                                        activeDirection = -1
                                        onDirectionChanged(0f, 0f)
                                    } else {
                                        val angle = atan2(-delta.y, delta.x)
                                        val deg = Math.toDegrees(angle.toDouble())
                                            .let { if (it < 0) it + 360 else it }
                                        val sector = ((deg + 22.5) / 45).toInt() % 8
                                        activeDirection = sector
                                        val (rx, ry) = directionVectors[sector]
                                        onDirectionChanged(rx, ry)
                                    }
                                    change.consume()
                                } else {
                                    activePointerId = null
                                    activeDirection = -1
                                    onDirectionChanged(0f, 0f)
                                    change.consume()
                                }
                            }
                        }
                    }
                }
            }
    ) {
        val center = Offset(this.size.width / 2f, this.size.height / 2f)
        val r = this.size.width / 2f

        // Base circle
        drawCircle(color = baseColor, radius = r, center = center)

        // Center dot
        drawCircle(color = arrowColor.copy(alpha = 0.4f), radius = r * 0.15f, center = center)

        // Draw 4 cardinal arrow triangles
        val arrowTip = r * 0.85f
        val arrowBase = r * 0.45f
        val arrowHalfWidth = r * 0.18f

        // Up (sector 2) — lights up for sectors 1, 2, 3
        val upActive = activeDirection in intArrayOf(1, 2, 3)
        drawPath(
            Path().apply {
                moveTo(center.x, center.y - arrowTip)
                lineTo(center.x - arrowHalfWidth, center.y - arrowBase)
                lineTo(center.x + arrowHalfWidth, center.y - arrowBase)
                close()
            },
            color = if (upActive) activeColor else arrowColor
        )

        // Down (sector 6) — lights up for sectors 5, 6, 7
        val downActive = activeDirection in intArrayOf(5, 6, 7)
        drawPath(
            Path().apply {
                moveTo(center.x, center.y + arrowTip)
                lineTo(center.x - arrowHalfWidth, center.y + arrowBase)
                lineTo(center.x + arrowHalfWidth, center.y + arrowBase)
                close()
            },
            color = if (downActive) activeColor else arrowColor
        )

        // Left (sector 4) — lights up for sectors 3, 4, 5
        val leftActive = activeDirection in intArrayOf(3, 4, 5)
        drawPath(
            Path().apply {
                moveTo(center.x - arrowTip, center.y)
                lineTo(center.x - arrowBase, center.y - arrowHalfWidth)
                lineTo(center.x - arrowBase, center.y + arrowHalfWidth)
                close()
            },
            color = if (leftActive) activeColor else arrowColor
        )

        // Right (sector 0) — lights up for sectors 7, 0, 1
        val rightActive = activeDirection in intArrayOf(7, 0, 1)
        drawPath(
            Path().apply {
                moveTo(center.x + arrowTip, center.y)
                lineTo(center.x + arrowBase, center.y - arrowHalfWidth)
                lineTo(center.x + arrowBase, center.y + arrowHalfWidth)
                close()
            },
            color = if (rightActive) activeColor else arrowColor
        )

        // Draw 4 diagonal dots (smaller indicators between arrows)
        val dotRadius = r * 0.08f
        val dotDist = r * 0.65f
        for (i in arrayOf(1, 3, 5, 7)) {
            val angleRad = Math.toRadians(i * 45.0)
            val dx = center.x + cos(angleRad).toFloat() * dotDist
            val dy = center.y - sin(angleRad).toFloat() * dotDist
            drawCircle(
                color = if (activeDirection == i) activeColor else arrowColor.copy(alpha = 0.5f),
                radius = dotRadius,
                center = Offset(dx, dy)
            )
        }
    }
}
