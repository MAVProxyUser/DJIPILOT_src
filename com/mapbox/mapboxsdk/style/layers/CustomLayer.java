package com.mapbox.mapboxsdk.style.layers;

public class CustomLayer extends Layer {
    CustomLayer(long v) {
        super(v);
    }

    public CustomLayer(String s, long v) {
    }

    @Override  // com.mapbox.mapboxsdk.style.layers.Layer
    protected native void finalize() throws Throwable {
    }

    protected native void initialize(String arg1, long arg2) {
    }

    @Deprecated
    public void update() {
    }
}

