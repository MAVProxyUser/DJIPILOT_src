package com.qx.wz.dj.rtcm;

import android.os.Looper;

public class RtcmListenerWrapper extends ListenerBase {
    public RtcmListenerWrapper(QxRtcmListener qxRtcmListener0, Looper looper0) {
    }

    protected void onDataChanged(RtcmSnippet rtcmSnippet0) {
    }

    @Override  // com.qx.wz.dj.rtcm.ListenerBase
    protected void onDataChanged(Object object0) {
    }

    @Override  // com.qx.wz.dj.rtcm.ListenerBase
    public void onStatusChanged(int v, String s) {
        ((QxRtcmListener)this.mListener).onStatusChanged(v, s);
    }
}

