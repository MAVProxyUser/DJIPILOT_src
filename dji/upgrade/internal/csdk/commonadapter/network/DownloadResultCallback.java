package dji.upgrade.internal.csdk.commonadapter.network;

import dji.upgrade.internal.csdk.commonadapter.CommonNative;

public class DownloadResultCallback {
    private long mCppCallbackPtr;

    public DownloadResultCallback(long v) {
    }

    public void onResult(boolean z) {
    }

    public void release() {
        CommonNative.releaseNetworkCallback(this.mCppCallbackPtr);
    }
}

