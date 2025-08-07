package com.dji.mapkit.map.mapbox.controller;

import com.dji.mapkit.map.mapbox.plugin.Annotation;
import com.dji.mapkit.map.mapbox.plugin.Symbol;
import com.dji.mapkit.map.mapbox.plugin.SymbolManager;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.mapboxsdk.maps.MapView;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Style;
import com.mapbox.mapboxsdk.style.sources.GeoJsonSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class FixedRotationSymbolManager extends SymbolManager {
    private GeoJsonSource gZh;
    private final String layerId;

    public FixedRotationSymbolManager(MapView mapView0, MapboxMap mapboxMap0, Style style0, String s) {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Symbol)annotation0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Symbol symbol0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeoJsonSource geoJsonSource0) {
    }

    public final GeoJsonSource bVi() {
    }

    private final void bVj() {
        List list0 = new ArrayList();
        int v = this.gZT.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Object object0 = this.gZT.valueAt(v1);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(object0, "annotations.valueAt(i)");
            Feature feature0 = Feature.fromGeometry(((Symbol)object0).bVB(), ((Symbol)object0).bVC());
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(feature0, "Feature.fromGeometry(t.geometry, t.feature)");
            list0.add(feature0);
        }
        this.gZh.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureCollection.fromFeatures(list0));
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    public void bVk() {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    public void dw(List list0) {
    }

    public final String getLayerId() {
    }
}

