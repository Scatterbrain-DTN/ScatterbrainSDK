package net.ballmerlabs.scatterbrainsdk

import android.os.Bundle
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ConnectedDevice(
    val name: String,
    val type: ConnectedDeviceType,
    val params: Bundle,
    val state: ConnectedDeviceState
): Parcelable
