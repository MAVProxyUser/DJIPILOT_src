package com.dji.scan.qr.camera;

import android.os.Handler;
import android.os.HandlerThread;

class CameraThread {
    private final Object LOCK;
    private static final String TAG;
    private Handler handler;
    private static CameraThread hmd;
    private int openCount;
    private HandlerThread thread;

    static {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0) {
        Object object0 = this.LOCK;
        synchronized(object0) {
            this.cbx();
            this.handler.post(runnable0);
            return;
        }
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v) {
        Object object0 = this.LOCK;
        synchronized(object0) {
            this.cbx();
            this.handler.postDelayed(runnable0, v);
            return;
        }
    }

    private void cbx() {
    }

    protected void cby() {
    }

    public static CameraThread getInstance() {
        CameraThread cameraThread0;
        Class class0 = CameraThread.class;
        synchronized(class0) {
            if(CameraThread.hmd == null) {
                CameraThread.hmd = new CameraThread();
            }
            cameraThread0 = CameraThread.hmd;
        }
        return cameraThread0;
    }

    private void quit() {
    }
}

