package dji.mop.core;

import dji.sdksharedlib.extension.CacheHelper;

public class MOPCore {
    static {
    }

    public static int checkHWStatus() {
    }

    public static native int close(int arg0, int arg1) {
    }

    public static native int connect(int arg0, int arg1) {
    }

    public static native int create(int arg0, int arg1, int arg2) {
    }

    public static native int destroy(int arg0, int arg1) {
    }

    public static int getBandwidthLimit() {
        return CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheHelper.AP("UpBandwidth"), 0);
    }

    public static native int init() {
    }

    public static native int read(int arg0, int arg1, byte[] arg2, int arg3, int arg4) {
    }

    public static byte[] receiveData(int v) {
        return MOPNativeDelegation.dKg().receiveData(v);
    }

    public static native int releases() {
    }

    public static int sendData(byte[] arr_b, int v) {
    }

    public static int shutdown() {
    }

    public static native int write(int arg0, int arg1, byte[] arg2, int arg3, int arg4) {
    }
}

