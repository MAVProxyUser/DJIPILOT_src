package com.qx.wz.dj.rtcm;

public interface QxRtcmListener {
    void onRtcmChanged(RtcmSnippet arg1);

    void onStatusChanged(int arg1, String arg2);
}

