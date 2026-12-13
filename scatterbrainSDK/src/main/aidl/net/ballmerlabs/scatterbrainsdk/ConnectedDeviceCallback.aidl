// BoolCallback.aidl
package net.ballmerlabs.scatterbrainsdk;
import net.ballmerlabs.scatterbrainsdk.ConnectedDevice;

// Declare any non-default types here with import statements

interface ConnectedDeviceCallback {
    oneway void onError(in String error);
    oneway void onResult(in ConnectedDevice[] result);
}