package com.mapbox.mapboxsdk.snapshotter;

import android.graphics.Bitmap;
import android.graphics.PointF;
import com.mapbox.mapboxsdk.geometry.LatLng;

public class MapSnapshot {
    private Bitmap bitmap;
    private String[] inh;
    private boolean ini;
    private long nativePtr;

    private MapSnapshot(long v, Bitmap bitmap0, String[] arr_s, boolean z) {
        this.nativePtr = 0L;
        this.nativePtr = v;
        this.bitmap = bitmap0;
        this.inh = arr_s;
        this.ini = z;
    }

    protected String[] cxd() {
    }

    boolean cxe() {
    }

    @Override
    protected native void finalize() {
    }

    public Bitmap getBitmap() {
        return this.bitmap;
    }

    private native void initialize() {
    }

    public native LatLng latLngForPixel(PointF arg1) {
    }

    public native PointF pixelForLatLng(LatLng arg1) {
    }
}

