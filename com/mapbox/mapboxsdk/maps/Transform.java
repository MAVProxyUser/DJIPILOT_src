package com.mapbox.mapboxsdk.maps;

import android.graphics.PointF;
import android.os.Handler;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.camera.CameraUpdate;
import com.mapbox.mapboxsdk.geometry.LatLng;

public final class Transform implements OnCameraDidChangeListener {
    private static final String TAG;
    private final MapView hYk;
    private final Handler handler;
    private final NativeMap igi;
    private CameraChangeDispatcher ihy;
    private CameraPosition iiP;
    private CancelableCallback ikg;
    private final OnCameraDidChangeListener ikh;

    Transform(MapView mapView0, NativeMap nativeMap0, CameraChangeDispatcher cameraChangeDispatcher0) {
    }

    void Illlllllllll(double f) {
    }

    void Illlllllllllllll(double f) {
    }

    void Illllllllllllllll(double f) {
    }

    void Illlllllllllllllll(double f) {
    }

    void Illllllllllllllllll(double f) {
    }

    void Wwwwwwwwww(LatLng latLng0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPosition cameraPosition0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Double double0) {
    }

    static MapView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transform transform0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, long v) {
        if(v > 0L) {
            this.hYk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ikh);
        }
        this.igi.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, v);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, float f1, float f2, long v) {
        this.igi.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, ((double)f1), ((double)f2), v);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, PointF pointF0) {
    }

    static CameraChangeDispatcher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transform transform0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, float f1, float f2) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, PointF pointF0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.igi.cpV() + f, pointF0);
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMap mapboxMap0, CameraUpdate cameraUpdate0, int v, CancelableCallback mapboxMap$CancelableCallback0) {
    }

    final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMap mapboxMap0, CameraUpdate cameraUpdate0, int v, boolean z, CancelableCallback mapboxMap$CancelableCallback0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMap mapboxMap0, CameraUpdate cameraUpdate0, CancelableCallback mapboxMap$CancelableCallback0) {

        class com.mapbox.mapboxsdk.maps.Transform.3 implements Runnable {
            final Transform iki;
            final CancelableCallback ikj;

            com.mapbox.mapboxsdk.maps.Transform.3(Transform transform0, CancelableCallback mapboxMap$CancelableCallback0) {
            }

            @Override
            public void run() {
                CancelableCallback mapboxMap$CancelableCallback0 = this.ikj;
                if(mapboxMap$CancelableCallback0 != null) {
                    mapboxMap$CancelableCallback0.onFinish();
                }
            }
        }

    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMap mapboxMap0, MapboxMapOptions mapboxMapOptions0) {
    }

    LatLng bVK() {
        return this.igi.bVK();
    }

    double cpT() {
        double f;
        for(f = -this.igi.cpT(); (f > 360.0); f -= 360.0) {
        }
        while((f < 0.0)) {
            f += 360.0;
        }
        return f;
    }

    double cpU() {
    }

    double cuu() {
        return this.igi.cuu();
    }

    double cuv() {
        return this.igi.cuv();
    }

    void cux() {

        class com.mapbox.mapboxsdk.maps.Transform.4 implements Runnable {
            final Transform iki;
            final CancelableCallback ikj;

            com.mapbox.mapboxsdk.maps.Transform.4(Transform transform0, CancelableCallback mapboxMap$CancelableCallback0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public final CameraPosition cuy() {
    }

    void cuz() {
    }

    CameraPosition cvI() {
    }

    double cvJ() {
    }

    double cvK() {
        return this.igi.cpT();
    }

    LatLng cvL() {
    }

    double getMaxZoom() {
    }

    double getMinZoom() {
    }

    void nW(boolean z) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.MapView$OnCameraDidChangeListener
    public void onCameraDidChange(boolean z) {
        if(z) {
            this.cvI();
            CancelableCallback mapboxMap$CancelableCallback0 = this.ikg;
            if(mapboxMap$CancelableCallback0 != null) {
                this.ikg = null;
                com.mapbox.mapboxsdk.maps.Transform.2 transform$20 = new Runnable(mapboxMap$CancelableCallback0) {
                    final Transform iki;
                    final CancelableCallback ikj;

                    @Override
                    public void run() {
                        this.ikj.onFinish();
                    }
                };
                this.handler.post(transform$20);
            }
            this.ihy.crt();
            this.hYk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
    }

    class com.mapbox.mapboxsdk.maps.Transform.1 implements OnCameraDidChangeListener {
        final Transform iki;

        com.mapbox.mapboxsdk.maps.Transform.1() {
            Transform.this = transform0;
            super();
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapView$OnCameraDidChangeListener
        public void onCameraDidChange(boolean z) {
        }
    }

}

