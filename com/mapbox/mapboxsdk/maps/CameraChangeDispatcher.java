package com.mapbox.mapboxsdk.maps;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

class CameraChangeDispatcher implements OnCameraIdleListener, OnCameraMoveCanceledListener, OnCameraMoveListener, OnCameraMoveStartedListener {
    static class CameraChangeHandler extends Handler {
        private WeakReference igT;

        CameraChangeHandler(CameraChangeDispatcher cameraChangeDispatcher0) {
        }

        void Bx(int v) {
            CameraChangeDispatcher cameraChangeDispatcher0 = (CameraChangeDispatcher)this.igT.get();
            if(cameraChangeDispatcher0 != null) {
                if(v == 0) {
                    this.removeMessages(3);
                    this.removeMessages(2);
                    if(!CameraChangeDispatcher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraChangeDispatcher0) && ((this.hasMessages(3)) || (this.hasMessages(2)))) {
                        return;
                    }
                }
                Message message0 = new Message();
                message0.what = v;
                this.sendMessage(message0);
            }
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private static final int IDLE;
    private static final int aAc;
    private final CameraChangeHandler igK;
    private boolean igL;
    private int igM;
    private final CopyOnWriteArrayList igN;
    private final CopyOnWriteArrayList igO;
    private final CopyOnWriteArrayList igP;
    private final CopyOnWriteArrayList igQ;
    private static final int igR;
    private static final int igS;

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraChangeDispatcher cameraChangeDispatcher0) {
        return cameraChangeDispatcher0.igL;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraChangeDispatcher cameraChangeDispatcher0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraChangeDispatcher cameraChangeDispatcher0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraChangeDispatcher cameraChangeDispatcher0) {
        cameraChangeDispatcher0.ctz();
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraIdleListener mapboxMap$OnCameraIdleListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraMoveCanceledListener mapboxMap$OnCameraMoveCanceledListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraMoveListener mapboxMap$OnCameraMoveListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraMoveStartedListener mapboxMap$OnCameraMoveStartedListener0) {
        if(this.igN.contains(mapboxMap$OnCameraMoveStartedListener0)) {
            this.igN.remove(mapboxMap$OnCameraMoveStartedListener0);
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraChangeDispatcher cameraChangeDispatcher0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraIdleListener mapboxMap$OnCameraIdleListener0) {
        this.igQ.add(mapboxMap$OnCameraIdleListener0);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraMoveCanceledListener mapboxMap$OnCameraMoveCanceledListener0) {
        this.igO.add(mapboxMap$OnCameraMoveCanceledListener0);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraMoveListener mapboxMap$OnCameraMoveListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraMoveStartedListener mapboxMap$OnCameraMoveStartedListener0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnCameraMoveListener
    public void bVy() {
        this.igK.Bx(1);
    }

    @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnCameraIdleListener
    public void crt() {
    }

    private void ctA() {
    }

    private void ctB() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnCameraMoveCanceledListener
    public void ctx() {
    }

    private void cty() {
    }

    private void ctz() {
    }

    void onDestroy() {
        this.igK.removeCallbacksAndMessages(null);
        this.igN.clear();
        this.igO.clear();
        this.igP.clear();
        this.igQ.clear();
    }

    @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnCameraMoveStartedListener
    public void yW(int v) {
    }
}

