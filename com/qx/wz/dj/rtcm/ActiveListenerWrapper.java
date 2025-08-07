package com.qx.wz.dj.rtcm;

import android.os.Looper;

public class ActiveListenerWrapper extends ListenerBase {
    private String mDeviceId;
    private String mDeviceType;

    public ActiveListenerWrapper(QxActiveAccountListener qxActiveAccountListener0, String s, String s1, Looper looper0) {
    }

    public String getDeviceId() {
    }

    public String getDeviceType() {
    }

    @Override  // com.qx.wz.dj.rtcm.ListenerBase
    protected void onStatusChanged(int v, String s) {
    }
}

