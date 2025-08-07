package com.dji.mapkit.map.mapbox.controller;

import com.dji.mapkit.map.mapbox.plugin.Annotation;
import com.dji.mapkit.map.mapbox.plugin.Circle;
import com.dji.mapkit.map.mapbox.plugin.CircleManager;
import com.mapbox.mapboxsdk.maps.MapView;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Style;
import com.mapbox.mapboxsdk.style.sources.GeoJsonSource;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class CustomCircleManager extends CircleManager {
    private GeoJsonSource gZh;
    private final String layerId;

    public CustomCircleManager(MapView mapView0, MapboxMap mapboxMap0, Style style0, String s) {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Circle)annotation0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Circle circle0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeoJsonSource geoJsonSource0) {
    }

    public final GeoJsonSource bVi() {
    }

    private final void bVj() {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    public void dw(List list0) {
        if(list0 == null) {
            Intrinsics.erq();
        }
        for(Object object0: list0) {
            this.gZT.put(((Circle)object0).getId(), ((Circle)object0));
        }
        this.bVj();
    }

    public final String getLayerId() {
    }
}

