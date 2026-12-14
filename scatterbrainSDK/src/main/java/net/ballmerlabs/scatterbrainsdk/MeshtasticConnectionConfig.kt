package net.ballmerlabs.scatterbrainsdk

import android.os.Bundle
import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Parcelize
@Serializable
data class MeshtasticConnectionConfig(
    val mode: MeshtasticMode,
    val connection: String,
    val disable: Boolean = false
): Parcelable {
    fun key() = "$mode:$connection"
    fun connectedDevice(state: ConnectedDeviceState): ConnectedDevice {
        return when(mode) {
            MeshtasticMode.BLUETOOTH -> {
                ConnectedDevice(
                    type = ConnectedDeviceType.MESHTASTIC_BLE,
                    params =  Bundle().apply {
                        putString("mac", connection)
                    },
                    name = connection,
                    state = state
                )
            }
            MeshtasticMode.TCP -> {
                ConnectedDevice(
                    type = ConnectedDeviceType.MESHTASTIC_TCP,
                    params = Bundle().apply {
                        putString("connection", connection)
                    },
                    name = "tcp device",
                    state = state
                )
            }
        }
    }

    companion object {
        fun fromConnectedDevice(device: ConnectedDevice): MeshtasticConnectionConfig? {
            return when(device.type) {
                ConnectedDeviceType.MESHTASTIC_BLE -> {
                    val mac = device.params.getString("mac")
                    if (mac != null) {
                        MeshtasticConnectionConfig(
                            mode = MeshtasticMode.BLUETOOTH,
                            connection = mac
                        )
                    } else {
                        null
                    }
                }
                ConnectedDeviceType.MESHTASTIC_TCP -> {
                    val connection = device.params.getString("connection")
                    if (connection != null) {
                        MeshtasticConnectionConfig(
                            mode = MeshtasticMode.TCP,
                            connection = connection
                        )
                    } else {
                        null
                    }
                }
            }
        }
    }
}