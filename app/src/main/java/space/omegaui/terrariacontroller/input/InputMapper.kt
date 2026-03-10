package space.omegaui.terrariacontroller.input

import space.omegaui.terrariacontroller.bluetooth.BluetoothHidManager
import space.omegaui.terrariacontroller.bluetooth.HidConstants
import space.omegaui.terrariacontroller.bluetooth.HidReportBuilder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class InputMapper(private val hidManager: BluetoothHidManager) {

    companion object {
        private const val TICK_MS = 16L // ~60 Hz
        private const val DEAD_ZONE = 0.2f
        private const val MOUSE_SENSITIVITY = 6f
    }

    // Left joystick (WASD)
    @Volatile var leftAngle: Float = 0f
    @Volatile var leftDisplacement: Float = 0f

    // Right joystick (mouse)
    @Volatile var rightRawX: Float = 0f
    @Volatile var rightRawY: Float = 0f
    @Volatile var rightDisplacement: Float = 0f

    // Button states
    private val pressedButtons = mutableSetOf<GameButton>()
    private var scrollCooldown = 0

    private var reportJob: Job? = null

    fun setButtonPressed(button: GameButton, pressed: Boolean) {
        synchronized(pressedButtons) {
            if (pressed) pressedButtons.add(button) else pressedButtons.remove(button)
        }
    }

    fun start(scope: CoroutineScope) {
        reportJob = scope.launch(Dispatchers.Default) {
            while (isActive) {
                sendReports()
                delay(TICK_MS)
            }
        }
    }

    fun stop() {
        reportJob?.cancel()
        reportJob = null
    }

    private fun sendReports() {
        val keycodes = mutableListOf<Byte>()

        // Left joystick -> WASD (8 sectors of 45 degrees)
        if (leftDisplacement > DEAD_ZONE) {
            val deg = Math.toDegrees(leftAngle.toDouble()).let { if (it < 0) it + 360 else it }
            when {
                deg < 22.5 || deg >= 337.5 -> keycodes.add(HidConstants.KEY_D)
                deg < 67.5 -> { keycodes.add(HidConstants.KEY_D); keycodes.add(HidConstants.KEY_W) }
                deg < 112.5 -> keycodes.add(HidConstants.KEY_W)
                deg < 157.5 -> { keycodes.add(HidConstants.KEY_A); keycodes.add(HidConstants.KEY_W) }
                deg < 202.5 -> keycodes.add(HidConstants.KEY_A)
                deg < 247.5 -> { keycodes.add(HidConstants.KEY_A); keycodes.add(HidConstants.KEY_S) }
                deg < 292.5 -> keycodes.add(HidConstants.KEY_S)
                else -> { keycodes.add(HidConstants.KEY_D); keycodes.add(HidConstants.KEY_S) }
            }
        }

        // Button states -> keycodes, mouse buttons, and scroll wheel
        var mouseButtons = 0
        var wheel = 0
        if (scrollCooldown > 0) scrollCooldown--
        synchronized(pressedButtons) {
            for (button in pressedButtons) {
                when (button.reportType) {
                    ReportType.KEYBOARD -> keycodes.add(button.keycode)
                    ReportType.MOUSE -> {
                        mouseButtons = mouseButtons or button.mouseButtonMask
                        if (button.wheelDelta != 0 && scrollCooldown == 0) {
                            wheel += button.wheelDelta
                        }
                    }
                }
            }
        }
        if (wheel != 0) scrollCooldown = 6 // ~100ms cooldown at 60Hz

        // Send keyboard report
        val keyboardReport = HidReportBuilder.buildKeyboardReport(keycodes = keycodes)
        hidManager.sendKeyboardReport(keyboardReport)

        // Right joystick -> mouse delta
        var dx = 0
        var dy = 0
        if (rightDisplacement > DEAD_ZONE) {
            dx = (rightRawX * MOUSE_SENSITIVITY).toInt()
            dy = (rightRawY * MOUSE_SENSITIVITY).toInt()
        }

        // Send mouse report
        val mouseReport = HidReportBuilder.buildMouseReport(
            buttons = mouseButtons, dx = dx, dy = dy, wheel = wheel
        )
        hidManager.sendMouseReport(mouseReport)
    }
}
