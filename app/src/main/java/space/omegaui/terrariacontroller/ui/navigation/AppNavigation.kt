package space.omegaui.terrariacontroller.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import space.omegaui.terrariacontroller.bluetooth.BluetoothHidManager
import space.omegaui.terrariacontroller.ui.screens.AboutScreen
import space.omegaui.terrariacontroller.ui.screens.ConnectionScreen
import space.omegaui.terrariacontroller.ui.screens.ControllerScreen

@Composable
fun AppNavigation(hidManager: BluetoothHidManager) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "connection") {
        composable("connection") {
            ConnectionScreen(
                hidManager = hidManager,
                onConnected = {
                    navController.navigate("controller") {
                        popUpTo("connection") { inclusive = true }
                    }
                },
                onAbout = {
                    navController.navigate("about")
                }
            )
        }
        composable("controller") {
            ControllerScreen(hidManager = hidManager)
        }
        composable("about") {
            AboutScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
