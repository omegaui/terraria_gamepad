package space.omegaui.terrariacontroller.ui.screens

import android.annotation.SuppressLint
import android.bluetooth.BluetoothDevice
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import space.omegaui.terrariacontroller.bluetooth.BluetoothHidManager
import space.omegaui.terrariacontroller.bluetooth.ConnectionState
import space.omegaui.terrariacontroller.ui.theme.DarkBackground
import space.omegaui.terrariacontroller.ui.theme.DarkSurface
import space.omegaui.terrariacontroller.ui.theme.DimText
import space.omegaui.terrariacontroller.ui.theme.LightText
import space.omegaui.terrariacontroller.ui.theme.TerrariaGreen

@SuppressLint("MissingPermission")
@Composable
fun ConnectionScreen(
    hidManager: BluetoothHidManager,
    onConnected: () -> Unit,
    onAbout: () -> Unit
) {
    val connectionState by hidManager.connectionState.collectAsState()
    val pairedDevices = remember { hidManager.getPairedDevices() }

    LaunchedEffect(connectionState) {
        if (connectionState == ConnectionState.CONNECTED) {
            onConnected()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Terraria Controller",
                color = TerrariaGreen,
                fontSize = 28.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Status: ${connectionState.name}",
                color = DimText,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Paired Devices",
                color = LightText,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (pairedDevices.isEmpty()) {
                Text(
                    text = "No paired devices. Pair your tablet in system Bluetooth settings first.",
                    color = DimText,
                    fontSize = 14.sp
                )
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(pairedDevices) { device ->
                        DeviceItem(
                            device = device,
                            enabled = connectionState == ConnectionState.REGISTERED,
                            onClick = { hidManager.connectToDevice(device) }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "About",
                color = DimText,
                fontSize = 14.sp,
                modifier = Modifier
                    .clickable { onAbout() }
                    .background(DarkSurface, RoundedCornerShape(8.dp))
                    .padding(horizontal = 20.dp, vertical = 8.dp)
            )
        }
    }
}

@SuppressLint("MissingPermission")
@Composable
private fun DeviceItem(
    device: BluetoothDevice,
    enabled: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(DarkSurface, RoundedCornerShape(8.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = device.name ?: "Unknown",
                color = LightText,
                fontSize = 16.sp
            )
            Text(
                text = device.address,
                color = DimText,
                fontSize = 12.sp
            )
        }

        Button(
            onClick = onClick,
            enabled = enabled,
            colors = ButtonDefaults.buttonColors(containerColor = TerrariaGreen)
        ) {
            Text("Connect")
        }
    }
}
