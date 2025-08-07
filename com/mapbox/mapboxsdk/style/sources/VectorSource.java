package com.mapbox.mapboxsdk.style.sources;

import android.net.Uri;
import com.mapbox.geojson.Feature;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class VectorSource extends Source {
    VectorSource(long v) {
    }

    public VectorSource(String s, Uri uri0) {
    }

    public VectorSource(String s, TileSet tileSet0) {
        this.initialize(s, tileSet0.cBA());
    }

    public VectorSource(String s, String s1) {
    }

    public VectorSource(String s, URL uRL0) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s, Expression expression0) {
        this.checkThread();
        Feature[] arr_feature = this.querySourceFeatures(arr_s, (expression0 == null ? null : expression0.toArray()));
        return arr_feature != null ? Arrays.asList(arr_feature) : new ArrayList();
    }

    @Override
    protected native void finalize() throws Throwable {
    }

    public String getUri() {
    }

    public String getUrl() {
    }

    protected native void initialize(String arg1, Object arg2) {
    }

    protected native String nativeGetUrl() {
    }

    private native Feature[] querySourceFeatures(String[] arg1, Object[] arg2) {
    }
}

