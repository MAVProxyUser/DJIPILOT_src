package com.qx.wz.dj.rtcm;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.List;
import java.util.Map;

public class RtcmServiceManager implements QxActiveAccountListener, QxRtcmListener, QxRtcmPlanQueryListener {
    private final long DEBUGWARNING;
    private final String TAG;
    private Map mActiveListenerMap;
    Handler.Callback mCallback;
    private Handler mHandler;
    private Options mOptions;
    private Map mPlanQueryListenerMap;
    private Map mRtcmListenerMap;
    private int mStatus;

    public RtcmServiceManager(Looper looper0) {
    }

    static void access$000(RtcmServiceManager rtcmServiceManager0, RtcmSnippet rtcmSnippet0) {
    }

    static void access$100(RtcmServiceManager rtcmServiceManager0) {
    }

    static void access$200(RtcmServiceManager rtcmServiceManager0, Options options0) {
    }

    static void access$300(RtcmServiceManager rtcmServiceManager0, PlanQueryListenerWrapper planQueryListenerWrapper0) {
    }

    static void access$400(RtcmServiceManager rtcmServiceManager0, List list0) {
    }

    public void close() {
    }

    public QxAccount getAccount() {
    }

    public QxCoordSysRsp getCoordList() {
        return Ndk.getInstance().getCoordinateSystem();
    }

    public void init(Options options0) {
    }

    private boolean isSoLoadNormal() {
        return Ndk.getInstance().getErrors() == null;
    }

    public void noticeActiveStatus(int v, String s) {
    }

    private void noticeData(RtcmSnippet rtcmSnippet0) {
    }

    private void noticeData(List list0) {
    }

    public void noticeStatus(int v, String s) {
    }

    @Override  // com.qx.wz.dj.rtcm.QxActiveAccountListener
    public void onActiveAccountChanged(int v, String s) {
    }

    @Override  // com.qx.wz.dj.rtcm.QxRtcmListener
    public void onRtcmChanged(RtcmSnippet rtcmSnippet0) {
    }

    @Override  // com.qx.wz.dj.rtcm.QxRtcmPlanQueryListener
    public void onRtcmPlanQueryChanged(List list0) {
        Message.obtain(this.mHandler, 15, list0).sendToTarget();
    }

    @Override  // com.qx.wz.dj.rtcm.QxRtcmListener
    public void onStatusChanged(int v, String s) {
    }

    private void planQuery(PlanQueryListenerWrapper planQueryListenerWrapper0) {
    }

    private void printDebugWarning() {
    }

    public void recieveMessage(int v, Object object0) {
    }

    public void removeUpdates(Object object0) {
    }

    public void requestUpdates(Object object0) {
    }

    private void resetDsk(Options options0) {
    }

    public void sendGga(String s) {
    }

    private void soFail2Notice() {
    }

    class com.qx.wz.dj.rtcm.RtcmServiceManager.1 implements Handler.Callback {
        com.qx.wz.dj.rtcm.RtcmServiceManager.1(RtcmServiceManager rtcmServiceManager0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }

}

