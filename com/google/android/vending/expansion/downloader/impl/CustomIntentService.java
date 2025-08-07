package com.google.android.vending.expansion.downloader.impl;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;

public abstract class CustomIntentService extends Service {
    final class ServiceHandler extends Handler {
        public ServiceHandler(Looper looper0) {
            super(looper0);
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private static final String LOG_TAG;
    private static final int WHAT_MESSAGE;
    private String mName;
    private boolean mRedelivery;
    private volatile ServiceHandler mServiceHandler;
    private volatile Looper mServiceLooper;

    public CustomIntentService(String s) {
    }

    @Override  // android.app.Service
    public IBinder onBind(Intent intent0) {
    }

    @Override  // android.app.Service
    public void onCreate() {
    }

    @Override  // android.app.Service
    public void onDestroy() {
    }

    protected abstract void onHandleIntent(Intent arg1);

    @Override  // android.app.Service
    public void onStart(Intent intent0, int v) {
    }

    @Override  // android.app.Service
    public int onStartCommand(Intent intent0, int v, int v1) {
    }

    public void setIntentRedelivery(boolean z) {
    }

    protected abstract boolean shouldStop();
}

