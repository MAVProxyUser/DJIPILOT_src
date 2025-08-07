package com.mapbox.mapboxsdk.style.sources;

import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.Geometry;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GeoJsonSource extends Source {
    GeoJsonSource(long v) {
    }

    public GeoJsonSource(String s) {
    }

    public GeoJsonSource(String s, Feature feature0) {
    }

    public GeoJsonSource(String s, Feature feature0, GeoJsonOptions geoJsonOptions0) {
        this.initialize(s, geoJsonOptions0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(feature0);
    }

    public GeoJsonSource(String s, FeatureCollection featureCollection0) {
        this.initialize(s, null);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(featureCollection0);
    }

    public GeoJsonSource(String s, FeatureCollection featureCollection0, GeoJsonOptions geoJsonOptions0) {
    }

    public GeoJsonSource(String s, Geometry geometry0) {
        this.initialize(s, null);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(geometry0);
    }

    public GeoJsonSource(String s, Geometry geometry0, GeoJsonOptions geoJsonOptions0) {
        this.initialize(s, geoJsonOptions0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(geometry0);
    }

    public GeoJsonSource(String s, GeoJsonOptions geoJsonOptions0) {
    }

    public GeoJsonSource(String s, String s1) {
    }

    public GeoJsonSource(String s, String s1, GeoJsonOptions geoJsonOptions0) {
        if(s1 != null && !s1.startsWith("http") && !s1.startsWith("asset") && !s1.startsWith("file")) {
            this.initialize(s, geoJsonOptions0);
            this.sk(s1);
            return;
        }
        throw new IllegalArgumentException("Expected a raw json body");
    }

    public GeoJsonSource(String s, URI uRI0) {
    }

    public GeoJsonSource(String s, URI uRI0, GeoJsonOptions geoJsonOptions0) {
    }

    public GeoJsonSource(String s, URL uRL0) {
    }

    public GeoJsonSource(String s, URL uRL0, GeoJsonOptions geoJsonOptions0) {
    }

    public List Cccccccccc(Expression expression0) {
        this.checkThread();
        Feature[] arr_feature = this.querySourceFeatures((expression0 == null ? null : expression0.toArray()));
        return arr_feature != null ? Arrays.asList(arr_feature) : new ArrayList();
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwww(Feature feature0) {
    }

    public FeatureCollection Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Feature feature0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Feature feature0) {
    }

    @Deprecated
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(URL uRL0) {
        this.checkThread();
        this.setUrl(uRL0.toExternalForm());
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
        if(this.detached) {
            return;
        }
        this.checkThread();
        this.nativeSetGeometry(geometry0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureCollection featureCollection0) {
    }

    public FeatureCollection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Feature feature0, long v, long v1) {
    }

    @Override
    protected native void finalize() throws Throwable {
    }

    public String getUri() {
        this.checkThread();
        return this.nativeGetUrl();
    }

    public String getUrl() {
        this.checkThread();
        return this.nativeGetUrl();
    }

    protected native void initialize(String arg1, Object arg2) {
    }

    private native Feature[] nativeGetClusterChildren(Feature arg1) {
    }

    private native int nativeGetClusterExpansionZoom(Feature arg1) {
    }

    private native Feature[] nativeGetClusterLeaves(Feature arg1, long arg2, long arg3) {
    }

    protected native String nativeGetUrl() {
    }

    private native void nativeSetFeature(Feature arg1) {
    }

    private native void nativeSetFeatureCollection(FeatureCollection arg1) {
    }

    private native void nativeSetGeoJsonString(String arg1) {
    }

    private native void nativeSetGeometry(Geometry arg1) {
    }

    protected native void nativeSetUrl(String arg1) {
    }

    private native Feature[] querySourceFeatures(Object[] arg1) {
    }

    public void setUri(URI uRI0) {
        this.sl(uRI0.toString());
    }

    @Deprecated
    public void setUrl(String s) {
        this.checkThread();
        this.nativeSetUrl(s);
    }

    public void sk(String s) {
    }

    public void sl(String s) {
    }
}

