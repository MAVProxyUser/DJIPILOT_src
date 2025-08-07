package com.mapbox.mapboxsdk.style.sources;

import android.graphics.Bitmap;
import com.mapbox.mapboxsdk.geometry.LatLngQuad;
import java.net.URI;
import java.net.URL;

public class ImageSource extends Source {
    ImageSource(long v) {
    }

    public ImageSource(String s, LatLngQuad latLngQuad0, int v) {
    }

    public ImageSource(String s, LatLngQuad latLngQuad0, Bitmap bitmap0) {
        this.initialize(s, latLngQuad0);
        this.Illllllllllllllllllllllllllll(bitmap0);
    }

    public ImageSource(String s, LatLngQuad latLngQuad0, URI uRI0) {
    }

    public ImageSource(String s, LatLngQuad latLngQuad0, URL uRL0) {
    }

    public void Illllllllllllllllllllllllllll(Bitmap bitmap0) {
    }

    @Deprecated
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(URL uRL0) {
        this.setUrl(uRL0.toExternalForm());
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngQuad latLngQuad0) {
        this.checkThread();
        this.nativeSetCoordinates(latLngQuad0);
    }

    @Override
    protected native void finalize() throws Throwable {
    }

    public String getUri() {
    }

    public String getUrl() {
    }

    protected native void initialize(String arg1, LatLngQuad arg2) {
    }

    protected native String nativeGetUrl() {
    }

    protected native void nativeSetCoordinates(LatLngQuad arg1) {
    }

    protected native void nativeSetImage(Bitmap arg1) {
    }

    protected native void nativeSetUrl(String arg1) {
    }

    public void setImage(int v) throws IllegalArgumentException {
    }

    public void setUri(URI uRI0) {
    }

    public void setUrl(String s) {
    }

    public void sl(String s) {
        this.checkThread();
        this.nativeSetUrl(s);
    }
}

