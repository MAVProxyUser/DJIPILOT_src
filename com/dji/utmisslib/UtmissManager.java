package com.dji.utmisslib;

import com.dji.utmisslib.callback.NetworkHandlerCallback;
import com.dji.utmisslib.common.CallBack2;
import com.dji.utmisslib.common.CallBack;
import com.dji.utmisslib.jni.JNIUtmiss;

public class UtmissManager {
    private NetworkHandlerCallback mNetworkHandler;
    private static volatile UtmissManager sInstance;

    public void OnCountryCodeChanged(String s) {
        JNIUtmiss.native_OnCountryCodeChanged(s);
    }

    public void SetSimulatorEnableRecord(boolean z) {
        JNIUtmiss.native_SetSimulatorEnableRecord(z);
    }

    public static UtmissManager getInstance() {
    }

    public NetworkHandlerCallback getNetworkHandler() {
    }

    public void getUploadRecord(CallBack callBack0) {
        JNIUtmiss.native_GetUploadRecrod(new -..Lambda.UtmissManager.2JkZP4Ro_K6UTi1ca-x64fg16Y0(callBack0));
    }

    public UploadStatus getUploadStatus() {
        return UploadStatus.find(JNIUtmiss.native_GetUploadStatus());
    }

    public int init(String s, String s1, String s2) {
        return JNIUtmiss.native_InitUtmissUpload(s, s1, s2);
    }

    static void lambda$getUploadRecord$3(CallBack callBack0, UtmissUploadRecord utmissUploadRecord0) {
    }

    static void lambda$listenOrderID$4(CallBack callBack0, String s) {
    }

    static void lambda$listenUploadStatus$2(CallBack callBack0, int v) {
    }

    static void lambda$setSubscribeHandle$0(CallBack2 callBack20, int v, int v1) {
    }

    static void lambda$setSubscribeHandle$1(CallBack2 callBack20, int v, int v1) {
    }

    public void listenOrderID(CallBack callBack0) {
    }

    public void listenUploadStatus(CallBack callBack0) {
        JNIUtmiss.native_ListenUploadStatus(new -..Lambda.UtmissManager.P40YjsXJx6bWklCuj2PcM64jyLw(callBack0));
    }

    public void onPush(int v, int v1, byte[] arr_b, int v2) {
        JNIUtmiss.native_OnPush(v, v1, arr_b, v2);
    }

    public int setManufactureAndUASId(String s, String s1) {
    }

    public void setNetworkHandler(NetworkHandlerCallback networkHandlerCallback0) {
    }

    public int setSerialNumber(String s) {
    }

    public int setSubscribeHandle(CallBack2 callBack20, CallBack2 callBack21) {
    }

    public void unInit() {
        JNIUtmiss.native_UninitUtmissUpload();
    }
}

