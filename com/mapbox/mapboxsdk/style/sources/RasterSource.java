package com.mapbox.mapboxsdk.style.sources;

import java.net.URI;
import java.net.URL;

public class RasterSource extends Source {
    public static final int ipE;

    RasterSource(long v) {
    }

    public RasterSource(String s, TileSet tileSet0) {
    }

    public RasterSource(String s, TileSet tileSet0, int v) {
    }

    public RasterSource(String s, String s1) {
    }

    public RasterSource(String s, String s1, int v) {
        this.initialize(s, s1, v);
    }

    public RasterSource(String s, URI uRI0) {
    }

    public RasterSource(String s, URL uRL0) {
    }

    @Override
    protected native void finalize() throws Throwable {
    }

    public String getUri() {
    }

    public String getUrl() {
    }

    protected native void initialize(String arg1, Object arg2, int arg3) {
    }

    protected native String nativeGetUrl() {
    }
}

