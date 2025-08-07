package com.mapbox.mapboxsdk.style.layers;

import com.google.gson.JsonElement;

public abstract class Layer {
    private static final String TAG;
    private boolean detached;
    private boolean invalidated;
    private long nativePtr;

    static {
    }

    public Layer() {
    }

    protected Layer(long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(PropertyValue[] arr_propertyValue) {
    }

    public void bA(float f) {
    }

    protected void checkThread() {
    }

    public PropertyValue czc() {
    }

    private Object er(Object object0) {
    }

    @Override
    protected native void finalize() throws Throwable {
    }

    public String getId() {
        this.checkThread();
        return this.nativeGetId();
    }

    public float getMaxZoom() {
    }

    public float getMinZoom() {
    }

    public long getNativePtr() {
        return this.nativePtr;
    }

    public boolean isDetached() {
    }

    protected native JsonElement nativeGetFilter() {
    }

    protected native String nativeGetId() {
    }

    protected native float nativeGetMaxZoom() {
    }

    protected native float nativeGetMinZoom() {
    }

    protected native String nativeGetSourceId() {
    }

    protected native String nativeGetSourceLayer() {
    }

    protected native Object nativeGetVisibility() {
    }

    protected native void nativeSetFilter(Object[] arg1) {
    }

    protected native void nativeSetLayoutProperty(String arg1, Object arg2) {
    }

    protected native void nativeSetMaxZoom(float arg1) {
    }

    protected native void nativeSetMinZoom(float arg1) {
    }

    protected native void nativeSetPaintProperty(String arg1, Object arg2) {
    }

    protected native void nativeSetSourceLayer(String arg1) {
    }

    public void setDetached() {
        this.detached = true;
    }

    public void setMaxZoom(float f) {
        this.checkThread();
        this.nativeSetMaxZoom(f);
    }
}

