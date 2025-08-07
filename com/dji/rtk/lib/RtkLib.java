package com.dji.rtk.lib;

public final class RtkLib {
    public interface OnHandleRtcmDataListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwww(byte[] arg1, int arg2);
    }

    private static final String TAG;
    private static RtkLib instance;
    private OnHandleRtcmDataListener onHandleRtcmDataListener;

    static {
    }

    public static RtkLib getInstance() {
    }

    public void handleSourceRtcmData(byte[] arr_b, int v) {
    }

    private native void nativeHandleSourceRtcmData(byte[] arg1, int arg2) {
    }

    private native void nativeRegisterRtcmDataCallback() {
    }

    private native void nativeUnRegisterRtcmDataCallback() {
    }

    private void onHandleRtcmDataCallback(byte[] arr_b, int v) {
    }

    public void setOnHandleRtcmDataListener(OnHandleRtcmDataListener rtkLib$OnHandleRtcmDataListener0) {
    }
}

