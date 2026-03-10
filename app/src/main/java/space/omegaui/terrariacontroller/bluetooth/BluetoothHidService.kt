package space.omegaui.terrariacontroller.bluetooth

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Binder
import android.os.IBinder
import androidx.core.app.NotificationCompat
import space.omegaui.terrariacontroller.MainActivity

class BluetoothHidService : Service() {

    companion object {
        private const val CHANNEL_ID = "terraria_controller_channel"
        private const val NOTIFICATION_ID = 1
    }

    private lateinit var hidManager: BluetoothHidManager

    inner class LocalBinder : Binder() {
        val manager: BluetoothHidManager get() = hidManager
    }

    private val binder = LocalBinder()

    override fun onCreate() {
        super.onCreate()
        hidManager = BluetoothHidManager(this)
        createNotificationChannel()
        val notification = buildNotification()
        startForeground(
            NOTIFICATION_ID,
            notification,
            ServiceInfo.FOREGROUND_SERVICE_TYPE_CONNECTED_DEVICE
        )
        hidManager.start()
    }

    override fun onDestroy() {
        hidManager.stop()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder = binder

    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Terraria Controller",
            NotificationManager.IMPORTANCE_LOW
        ).apply {
            description = "Bluetooth HID controller service"
        }
        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(channel)
    }

    private fun buildNotification(): Notification {
        val intent = Intent(this, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            this, 0, intent, PendingIntent.FLAG_IMMUTABLE
        )
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Terraria Controller")
            .setContentText("Controller active")
            .setSmallIcon(android.R.drawable.ic_menu_manage)
            .setContentIntent(pendingIntent)
            .setOngoing(true)
            .build()
    }
}
