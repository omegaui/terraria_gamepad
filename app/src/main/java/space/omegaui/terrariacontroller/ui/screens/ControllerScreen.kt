package space.omegaui.terrariacontroller.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import space.omegaui.terrariacontroller.bluetooth.BluetoothHidManager
import space.omegaui.terrariacontroller.input.GameButton
import space.omegaui.terrariacontroller.input.InputMapper
import space.omegaui.terrariacontroller.ui.components.ActionButton
import space.omegaui.terrariacontroller.ui.components.DPad
import space.omegaui.terrariacontroller.ui.components.Joystick
import space.omegaui.terrariacontroller.ui.components.ToggleButton
import space.omegaui.terrariacontroller.ui.theme.DarkBackground
import space.omegaui.terrariacontroller.ui.theme.TerrariaBlue
import space.omegaui.terrariacontroller.ui.theme.TerrariaBrown
import space.omegaui.terrariacontroller.ui.theme.TerrariaGreen

@Composable
fun ControllerScreen(hidManager: BluetoothHidManager) {
    val coroutineScope = rememberCoroutineScope()
    val inputMapper = remember { InputMapper(hidManager) }

    DisposableEffect(Unit) {
        inputMapper.start(coroutineScope)
        onDispose { inputMapper.stop() }
    }

    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Left zone: WASD joystick + item scroll
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.weight(1f)
        ) {
            // Item scroll buttons
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ActionButton(
                    label = "▲",
                    size = 44.dp,
                    color = Color(0xFF616161),
                    pressedColor = Color(0xFF424242),
                    onPressChanged = { inputMapper.setButtonPressed(GameButton.SCROLL_UP, it) }
                )
                ActionButton(
                    label = "▼",
                    size = 44.dp,
                    color = Color(0xFF616161),
                    pressedColor = Color(0xFF424242),
                    onPressChanged = { inputMapper.setButtonPressed(GameButton.SCROLL_DOWN, it) }
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Joystick(
                size = 160.dp,
                thumbColor = TerrariaGreen,
                onStateChanged = { angle, displacement, _, _ ->
                    inputMapper.leftAngle = angle
                    inputMapper.leftDisplacement = displacement
                }
            )
        }

        // Center zone: Mount, Buff, Zoom
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
            modifier = Modifier.weight(0.5f)
        ) {
            ActionButton(
                label = "Mount",
                color = TerrariaBrown,
                pressedColor = Color(0xFF5D4037),
                onPressChanged = { inputMapper.setButtonPressed(GameButton.MOUNT, it) }
            )
            ActionButton(
                label = "Buff",
                color = TerrariaBrown,
                pressedColor = Color(0xFF5D4037),
                onPressChanged = { inputMapper.setButtonPressed(GameButton.BUFF, it) }
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ActionButton(
                    label = "−",
                    size = 44.dp,
                    color = Color(0xFF616161),
                    pressedColor = Color(0xFF424242),
                    onPressChanged = { inputMapper.setButtonPressed(GameButton.ZOOM_OUT, it) }
                )
                ActionButton(
                    label = "+",
                    size = 44.dp,
                    color = Color(0xFF616161),
                    pressedColor = Color(0xFF424242),
                    onPressChanged = { inputMapper.setButtonPressed(GameButton.ZOOM_IN, it) }
                )
            }
        }

        // Right zone
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.weight(1.2f)
        ) {
            // Top: Inventory + Map
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ActionButton(
                    label = "Inv",
                    color = Color(0xFF616161),
                    pressedColor = Color(0xFF424242),
                    onPressChanged = { inputMapper.setButtonPressed(GameButton.INVENTORY, it) }
                )
                ActionButton(
                    label = "Map",
                    color = Color(0xFF616161),
                    pressedColor = Color(0xFF424242),
                    onPressChanged = { inputMapper.setButtonPressed(GameButton.MAP, it) }
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Mid: QuickHeal + QuickMana
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ActionButton(
                    label = "Heal",
                    color = Color(0xFFC62828),
                    pressedColor = Color(0xFF8E0000),
                    onPressChanged = { inputMapper.setButtonPressed(GameButton.QUICK_HEAL, it) }
                )
                ActionButton(
                    label = "Mana",
                    color = TerrariaBlue,
                    pressedColor = Color(0xFF1565C0),
                    onPressChanged = { inputMapper.setButtonPressed(GameButton.QUICK_MANA, it) }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Bottom: D-pad (cursor) + action buttons
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                DPad(
                    size = 160.dp,
                    activeColor = TerrariaBlue,
                    onDirectionChanged = { rawX, rawY ->
                        inputMapper.rightRawX = rawX
                        inputMapper.rightRawY = rawY
                        inputMapper.rightDisplacement =
                            if (rawX != 0f || rawY != 0f) 1f else 0f
                    }
                )
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    ActionButton(
                        label = "Grapple",
                        color = TerrariaBrown,
                        pressedColor = Color(0xFF5D4037),
                        onPressChanged = { inputMapper.setButtonPressed(GameButton.GRAPPLE, it) }
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ToggleButton(
                            label = "Use",
                            size = 56.dp,
                            color = TerrariaGreen,
                            activeColor = Color(0xFFFF6F00),
                            onToggleChanged = { inputMapper.setButtonPressed(GameButton.USE_ITEM, it) }
                        )
                        ActionButton(
                            label = "Tap",
                            size = 56.dp,
                            color = TerrariaGreen,
                            pressedColor = Color(0xFF388E3C),
                            onPressChanged = { inputMapper.setButtonPressed(GameButton.QUICK_USE, it) }
                        )
                    }
                    ActionButton(
                        label = "Jump",
                        size = 64.dp,
                        color = TerrariaBlue,
                        pressedColor = Color(0xFF1565C0),
                        onPressChanged = { inputMapper.setButtonPressed(GameButton.JUMP, it) }
                    )
                }
            }
        }
    }
}
