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
import androidx.compose.ui.input.pointer.PointerId
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.atan2
import kotlin.math.sqrt

@Composable
fun Joystick(
    modifier: Modifier = Modifier,
    size: Dp = 150.dp,
    baseColor: Color = Color(0xFF2A2A2A),
    thumbColor: Color = Color(0xFF4CAF50),
    onStateChanged: (angle: Float, displacement: Float, rawX: Float, rawY: Float) -> Unit
) {
    var thumbOffset by remember { mutableStateOf(Offset.Zero) }
    var activePointerId by remember { mutableStateOf<PointerId?>(null) }

    Canvas(
        modifier = modifier
            .size(size)
            .pointerInput(Unit) {
                awaitPointerEventScope {
                    while (true) {
                        val event = awaitPointerEvent()
                        val center = Offset(this.size.width / 2f, this.size.height / 2f)
                        val maxRadius = this.size.width / 2f

                        for (change in event.changes) {
                            if (activePointerId == null && change.pressed) {
                                activePointerId = change.id
                            }

                            if (change.id == activePointerId) {
                                if (change.pressed) {
                                    val delta = change.position - center
                                    val dist = sqrt(delta.x * delta.x + delta.y * delta.y)
                                    val clampedDist = dist.coerceAtMost(maxRadius)
                                    val displacement = clampedDist / maxRadius

                                    thumbOffset = if (dist > 0f) {
                                        Offset(
                                            delta.x / dist * clampedDist,
                                            delta.y / dist * clampedDist
                                        )
                                    } else Offset.Zero

                                    val rawX = if (dist > 0f) delta.x / dist * displacement else 0f
                                    val rawY = if (dist > 0f) delta.y / dist * displacement else 0f
                                    val angle = atan2(-delta.y, delta.x) // up = positive angle

                                    onStateChanged(angle, displacement, rawX, rawY)
                                    change.consume()
                                } else {
                                    activePointerId = null
                                    thumbOffset = Offset.Zero
                                    onStateChanged(0f, 0f, 0f, 0f)
                                    change.consume()
                                }
                            }
                        }
                    }
                }
            }
    ) {
        val center = Offset(this.size.width / 2f, this.size.height / 2f)
        val baseRadius = this.size.width / 2f
        val thumbRadius = baseRadius * 0.35f

        drawCircle(color = baseColor, radius = baseRadius, center = center)
        drawCircle(color = thumbColor, radius = thumbRadius, center = center + thumbOffset)
    }
}
