package net.ballmerlabs.scatterbrainsdk

import android.graphics.Color

enum class ConnectedDeviceState {
    CONNECTED,
    CONNECTING,
    RECONNECTING,
    DISCONNECTING,
    DISCONNECTED;

    fun humanReadableName(): String {
        return when(this) {
            CONNECTED -> "Connected"
            DISCONNECTED -> "Disconnected"
            CONNECTING -> "Connecting"
            DISCONNECTING -> "Disconnecting"
            RECONNECTING -> "Reconnecting"
        }
    }

    fun color(): Int {
        return when(this) {
            CONNECTED -> Color.GREEN
            CONNECTING -> Color.YELLOW
            DISCONNECTING -> Color.MAGENTA
            DISCONNECTED -> Color.RED
            RECONNECTING -> Color.YELLOW
        }
    }
}