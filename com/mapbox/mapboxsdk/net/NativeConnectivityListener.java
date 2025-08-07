package com.mapbox.mapboxsdk.net;

class NativeConnectivityListener implements ConnectivityListener {
    private boolean invalidated;
    private long nativePtr;

    static {
    }

    NativeConnectivityListener() {
    }

    NativeConnectivityListener(long v) {
        this.nativePtr = v;
    }

    @Override
    protected native void finalize() throws Throwable {
    }

    protected native void initialize() {
    }

    protected native void nativeOnConnectivityStateChanged(boolean arg1) {
    }

    @Override  // com.mapbox.mapboxsdk.net.ConnectivityListener
    public void ou(boolean z) {
        this.nativeOnConnectivityStateChanged(z);
    }
}

