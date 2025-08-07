package com.dji.mapkit.map.mapbox.plugin;

import android.graphics.PointF;
import androidx.collection.LongSparseArray;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.maps.MapView;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Style;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import com.mapbox.mapboxsdk.style.layers.Layer;
import com.mapbox.mapboxsdk.style.layers.PropertyValue;
import com.mapbox.mapboxsdk.style.sources.GeoJsonOptions;
import com.mapbox.mapboxsdk.style.sources.GeoJsonSource;
import java.util.List;
import java.util.Map;

public abstract class AnnotationManager {
    private static final String TAG;
    private Style gYR;
    protected final LongSparseArray gZT;
    final Map gZU;
    final Map gZV;
    Expression gZW;
    private long gZX;
    protected Layer gZY;
    private GeoJsonSource gZZ;
    protected final MapboxMap gZy;
    private final String haa;
    private final CoreElementProvider hab;

    protected AnnotationManager(MapView mapView0, MapboxMap mapboxMap0, Style style0, CoreElementProvider coreElementProvider0, String s, GeoJsonOptions geoJsonOptions0) {
    }

    Annotation Wwwwwwwwwwwwwwwwwwwwwww(PointF pointF0) {
    }

    private Annotation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0) {
        long v = annotation0.getId();
        this.gZT.remove(v);
        this.bVk();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMap mapboxMap0, GeoJsonOptions geoJsonOptions0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeoJsonOptions geoJsonOptions0) {
        this.gZZ = this.hab.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(geoJsonOptions0);
        this.gZY = this.hab.bVV();
        this.gYR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gZZ);
        String s = this.haa;
        if(s == null) {
            this.gYR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gZY);
        }
        else {
            this.gYR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gZY, s);
        }
        this.bVJ();
        this.gZY.Wwwwwwwwwwwwwwwwwwwwwwwwwww(((PropertyValue[])this.gZV.values().toArray(new PropertyValue[0])));
        Expression expression0 = this.gZW;
        if(expression0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(expression0);
        }
        this.bVk();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeoJsonOptions geoJsonOptions0, Style style0) {
    }

    public Annotation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options options0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0) {
    }

    abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression arg1);

    public long bVF() {
    }

    public LongSparseArray bVG() {
    }

    void bVH() {
    }

    abstract String bVI();

    abstract void bVJ();

    public void bVk() {
    }

    public void deleteAll() {
    }

    public void dw(List list0) {
    }

    public List dx(List list0) {
    }

    public void dy(List list0) {
    }

    public static void lambda$fQ_sO5TcEOR2UMS0a59BB2uMqM8(AnnotationManager annotationManager0, MapboxMap mapboxMap0, GeoJsonOptions geoJsonOptions0) {
        annotationManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapboxMap0, geoJsonOptions0);
    }

    public static void lambda$oRpIOpG6LcNWe_n-hFwEaQzvmCI(AnnotationManager annotationManager0, GeoJsonOptions geoJsonOptions0, Style style0) {
    }

    void np(String s) {
    }

    protected abstract void nq(String arg1);
}

