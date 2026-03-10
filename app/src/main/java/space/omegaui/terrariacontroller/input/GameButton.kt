package space.omegaui.terrariacontroller.input

import space.omegaui.terrariacontroller.bluetooth.HidConstants

enum class ReportType { KEYBOARD, MOUSE }

enum class GameButton(
    val label: String,
    val reportType: ReportType,
    val keycode: Byte = HidConstants.KEY_NONE,
    val mouseButtonMask: Int = 0,
    val wheelDelta: Int = 0
) {
    JUMP("Jump", ReportType.KEYBOARD, keycode = HidConstants.KEY_SPACE),
    GRAPPLE("Grapple", ReportType.KEYBOARD, keycode = HidConstants.KEY_E),
    USE_ITEM("Use", ReportType.MOUSE, mouseButtonMask = HidConstants.MOUSE_BUTTON_LEFT),
    INVENTORY("Inventory", ReportType.KEYBOARD, keycode = HidConstants.KEY_ESCAPE),
    QUICK_HEAL("Heal", ReportType.KEYBOARD, keycode = HidConstants.KEY_H),
    QUICK_MANA("Mana", ReportType.KEYBOARD, keycode = HidConstants.KEY_J),
    MOUNT("Mount", ReportType.KEYBOARD, keycode = HidConstants.KEY_R),
    BUFF("Buff", ReportType.KEYBOARD, keycode = HidConstants.KEY_B),
    MAP("Map", ReportType.KEYBOARD, keycode = HidConstants.KEY_M),
    QUICK_USE("Tap", ReportType.MOUSE, mouseButtonMask = HidConstants.MOUSE_BUTTON_LEFT),
    SCROLL_UP("▲", ReportType.MOUSE, wheelDelta = -1),
    SCROLL_DOWN("▼", ReportType.MOUSE, wheelDelta = 1),
    ZOOM_IN("+", ReportType.KEYBOARD, keycode = HidConstants.KEY_EQUAL),
    ZOOM_OUT("−", ReportType.KEYBOARD, keycode = HidConstants.KEY_MINUS)
}
