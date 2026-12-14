package net.ballmerlabs.scatterbrainsdk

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
}