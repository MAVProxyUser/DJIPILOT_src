package com.mapbox.mapboxsdk.maps.renderer;

class MapRendererRunnable implements Runnable {
    private final long nativePtr;

    MapRendererRunnable(long v) {
        this.nativePtr = v;
    }

    @Override
    protected native void finalize() throws Throwable {
    }

    private native void nativeInitialize() {
    }

    @Override
    public native void run() {
    }
}

