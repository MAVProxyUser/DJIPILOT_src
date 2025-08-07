package dji.upgrade.internal.csdk.commonadapter;

import dji.upgrade.internal.csdk.commonadapter.pack.PackManagerAdapter.PackCmdType;
import dji.upgrade.internal.csdk.commonadapter.pack.PackManagerAdapter.PackRoute;

public class CommonNative {
    public static native void notifyDownloadProgress(long arg0, float arg1) {
    }

    public static native void notifyDownloadResult(long arg0, boolean arg1) {
    }

    public static native void notifyHttpResponseInfo(long arg0, String arg1, byte[] arg2, boolean arg3) {
    }

    public static native void notifyResponsePackInfo(long arg0, int arg1, PackRoute arg2, PackRoute arg3, byte[] arg4, int arg5, int arg6) {
    }

    public static native void releaseNetworkCallback(long arg0) {
    }

    public static native void updateDeviceState(long arg0, int arg1) {
    }

    public static native void updatePushPackInfo(long arg0, int arg1, PackCmdType arg2, PackRoute arg3, int arg4, byte[] arg5, int arg6) {
    }

    public static native void updateSystemState(int arg0) {
    }
}

