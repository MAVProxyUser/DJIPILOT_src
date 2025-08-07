package com.qx.wz.dj.rtcm;

public class Ndk {
    private static final String TAG;
    private QxActiveAccountListener mActiveListener;
    private QxRtcmPlanQueryListener mPlanQueryListener;
    private QxRtcmListener mRtcmListener;
    private static String sErrors;
    private static Ndk sNdk;

    static {
    }

    public native int authRetryClear() {
    }

    public native int authRetrySet(int arg1, int arg2) {
    }

    public native void cleanup() {
    }

    public native QxAccount getAccount() {
    }

    public native QxCoordSysRsp getCoordinateSystem() {
    }

    public String getErrors() {
    }

    public static Ndk getInstance() {
        if(Ndk.sNdk == null) {
            Class class0 = Ndk.class;
            synchronized(class0) {
                if(Ndk.sNdk == null) {
                    Ndk.sNdk = new Ndk();
                }
                return Ndk.sNdk;
            }
        }
        return Ndk.sNdk;
    }

    public native void init(boolean arg1) {
    }

    public native void objInit() {
    }

    public void onActiveStatusChanged(int v, String s) {
    }

    public void onDataChanged(byte[] arr_b, int v) {
        if(arr_b == null) {
            return;
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("onDataChanged:");
        stringBuilder0.append(v);
        RtcmSnippet rtcmSnippet0 = new RtcmSnippet(arr_b, 0, v);
        this.mRtcmListener.onRtcmChanged(rtcmSnippet0);
    }

    public void onPlanQueryChanged(int v, long v1) {
    }

    public void onPlanQueryChanged(QxRtcmPlan qxRtcmPlan0) {
    }

    public void onStatusChanged(int v) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("onStatusChanged:");
        stringBuilder0.append(v);
        this.mRtcmListener.onStatusChanged(v, null);
    }

    public native void planQuery() {
    }

    public native void resume() {
    }

    public native void sendGga(String arg1) {
    }

    public void setActiveListener(QxActiveAccountListener qxActiveAccountListener0) {
    }

    public native void setCoordinateSystem(int arg1) {
    }

    public void setPlanQueryListener(QxRtcmPlanQueryListener qxRtcmPlanQueryListener0) {
    }

    public void setRtcmListener(QxRtcmListener qxRtcmListener0) {
    }

    public native void settingConifg(String arg1, String arg2, String arg3, String arg4) {
    }

    public native void start() {
    }

    public native void stop() {
    }
}

