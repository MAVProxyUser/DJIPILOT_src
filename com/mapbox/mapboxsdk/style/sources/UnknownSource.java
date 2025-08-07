package com.mapbox.mapboxsdk.style.sources;

public class UnknownSource extends Source {
    UnknownSource(long v) {
        super(v);
    }

    @Override
    protected native void finalize() throws Throwable {
    }

    protected native void initialize() {
    }
}

