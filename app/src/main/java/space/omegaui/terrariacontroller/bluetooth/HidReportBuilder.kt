package space.omegaui.terrariacontroller.bluetooth

object HidReportBuilder {

    /**
     * Builds an 8-byte keyboard report.
     * Layout: [modifier, reserved, key1, key2, key3, key4, key5, key6]
     */
    fun buildKeyboardReport(modifier: Byte = 0, keycodes: List<Byte> = emptyList()): ByteArray {
        val report = ByteArray(HidConstants.KEYBOARD_REPORT_SIZE)
        report[0] = modifier
        // report[1] = 0x00 (reserved, already zero)
        for (i in keycodes.indices) {
            if (i >= 6) break
            report[i + 2] = keycodes[i]
        }
        return report
    }

    /**
     * Builds a 4-byte mouse report.
     * Layout: [buttons, dx, dy, wheel]
     */
    fun buildMouseReport(buttons: Int = 0, dx: Int = 0, dy: Int = 0, wheel: Int = 0): ByteArray {
        return byteArrayOf(
            buttons.toByte(),
            dx.coerceIn(-127, 127).toByte(),
            dy.coerceIn(-127, 127).toByte(),
            wheel.coerceIn(-127, 127).toByte()
        )
    }
}
