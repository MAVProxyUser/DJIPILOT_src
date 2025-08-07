package com.qx.wz.dj.rtcm;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

public final class QxRtcmManger {
    private final String TAG;
    private Handler.Callback mCallback;
    private Handler mHandler;
    private Object mLock;
    private Looper mLooper;
    RtcmServiceManager mServiceManager;
    private static QxRtcmManger sManager;

    static Object access$000(QxRtcmManger qxRtcmManger0) {
    }

    static Looper access$100(QxRtcmManger qxRtcmManger0) {
    }

    static void access$200(QxRtcmManger qxRtcmManger0, int v, Object object0) {
    }

    static Handler access$300(QxRtcmManger qxRtcmManger0) {
    }

    public void clearAuthRetryPolicy() {
    }

    public void close() {
    }

    public QxCoordSysRsp getCoordinateSystem() {
    }

    public static QxRtcmManger getIntance() {
    }

    public QxAccount getQxAccount() {
    }

    private RtcmServiceManager getServiceManager() {
    }

    public void init(Options options0) {
    }

    public void queryPlan(QxRtcmPlanQueryListener qxRtcmPlanQueryListener0) {
    }

    public void queryPlan(QxRtcmPlanQueryListener qxRtcmPlanQueryListener0, Looper looper0) {
    }

    public void removeUpdates(QxRtcmListener qxRtcmListener0) {
    }

    public void requestUpdates(QxRtcmListener qxRtcmListener0) {
    }

    public void requestUpdates(QxRtcmListener qxRtcmListener0, Looper looper0) {
    }

    public void resetDsk(Options options0) {
        if(options0 == null) {
            new NullPointerException("option is null").printStackTrace();
            return;
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("resetDsk option:");
        stringBuilder0.append(options0.toString());
        this.sendMessage(12, options0);
    }

    public void rtcmResume() {
    }

    public void sendGga(String s) {
    }

    private void sendMessage(int v, Object object0) {
    }

    private void sendMessageToService(int v, Object object0) {
    }

    public void setAuthRetryPolicy(int v, int v1) {
    }

    public void setCoordinateSystem(int v) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("setCoordinateSystem:");
        stringBuilder0.append(v);
        this.sendMessage(10, Integer.valueOf(v));
    }

    class com.qx.wz.dj.rtcm.QxRtcmManger.1 implements Handler.Callback {
        com.qx.wz.dj.rtcm.QxRtcmManger.1(QxRtcmManger qxRtcmManger0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }

}

