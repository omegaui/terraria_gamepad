package space.omegaui.terrariacontroller.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ToggleButton(
    label: String,
    modifier: Modifier = Modifier,
    size: Dp = 56.dp,
    color: Color = Color(0xFF4CAF50),
    activeColor: Color = Color(0xFFFF6F00),
    onToggleChanged: (Boolean) -> Unit
) {
    var isActive by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (isActive) 0.95f else 1f, label = "scale")
    val shape = RoundedCornerShape(12.dp)

    Box(
        modifier = modifier
            .size(size)
            .scale(scale)
            .background(
                color = if (isActive) activeColor else color,
                shape = shape
            )
            .then(
                if (isActive) Modifier.border(2.dp, Color.White, shape) else Modifier
            )
            .pointerInput(Unit) {
                detectTapGestures {
                    isActive = !isActive
                    onToggleChanged(isActive)
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = if (isActive) "$label ON" else label,
            color = Color.White,
            fontSize = 12.sp
        )
    }
}
