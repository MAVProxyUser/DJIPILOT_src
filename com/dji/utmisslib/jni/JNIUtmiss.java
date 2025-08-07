package com.dji.utmisslib.jni;

import com.dji.utmisslib.callback.JNIOrderIDCallback;
import com.dji.utmisslib.callback.JNISubscribeCallback;
import com.dji.utmisslib.callback.JNIUploadRecordCallback;
import com.dji.utmisslib.callback.JNIUploadStatusCallback;
import com.dji.utmisslib.callback.NetworkHandlerCallback;

public final class JNIUtmiss implements JNIProguardKeepTag {
    static {
    }

    public static native void native_GetUploadRecrod(JNIUploadRecordCallback arg0) {
    }

    public static native int native_GetUploadStatus() {
    }

    public static native int native_InitUtmissUpload(String arg0, String arg1, String arg2) {
    }

    public static native void native_ListenOrderID(JNIOrderIDCallback arg0) {
    }

    public static native void native_ListenUploadStatus(JNIUploadStatusCallback arg0) {
    }

    public static native void native_OnCountryCodeChanged(String arg0) {
    }

    public static native void native_OnPush(int arg0, int arg1, byte[] arg2, int arg3) {
    }

    public static native int native_SetManufactureAndUASId(String arg0, String arg1) {
    }

    public static native void native_SetNetworkHandler(NetworkHandlerCallback arg0) {
    }

    public static native int native_SetSerialNumber(String arg0) {
    }

    public static native void native_SetSimulatorEnableRecord(boolean arg0) {
    }

    public static native int native_SetSubscribeHandle(JNISubscribeCallback arg0, JNISubscribeCallback arg1) {
    }

    public static native void native_UninitUtmissUpload() {
    }
}

