package net.ballmerlabs.scatterbrainsdk

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
enum class ConnectedDeviceType : Parcelable {
    MESHTASTIC_BLE,
    MESHTASTIC_TCP
}