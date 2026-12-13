package net.ballmerlabs.scatterbrainsdk.internal

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
class RouterData(
    val connectedDevices: Boolean = false
): Parcelable