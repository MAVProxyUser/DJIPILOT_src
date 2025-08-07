package com.qx.wz.dj.rtcm;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

public class ListenerBase implements Handler.Callback {
    final int DATA;
    final int STATUS;
    Handler handler;
    Object mListener;

    public ListenerBase(Object object0, Looper looper0) {
        this.STATUS = 1;
        this.DATA = 2;
        this.handler = new Handler(looper0, this);
        this.mListener = object0;
    }

    public Object getListener() {
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
    }

    protected void onDataChanged(Object object0) {
    }

    protected void onStatusChanged(int v, String s) {
    }

    protected void sendCode(int v, String s) {
    }

    protected void sendData(Object object0) {
    }
}

