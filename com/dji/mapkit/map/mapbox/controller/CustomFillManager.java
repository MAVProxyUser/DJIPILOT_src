package com.dji.mapkit.map.mapbox.controller;

import com.dji.mapkit.map.mapbox.plugin.Annotation;
import com.dji.mapkit.map.mapbox.plugin.Fill;
import com.dji.mapkit.map.mapbox.plugin.FillManager;
import com.mapbox.mapboxsdk.maps.MapView;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Style;
import com.mapbox.mapboxsdk.style.layers.FillLayer;
import com.mapbox.mapboxsdk.style.layers.PropertyFactory;
import com.mapbox.mapboxsdk.style.layers.PropertyValue;
import com.mapbox.mapboxsdk.style.sources.GeoJsonSource;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class CustomFillManager extends FillManager {
    private GeoJsonSource gZh;
    private final String layerId;

    public CustomFillManager(MapView mapView0, MapboxMap mapboxMap0, Style style0, String s) {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fill fill0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeoJsonSource geoJsonSource0) {
    }

    public final GeoJsonSource bVi() {
    }

    private final void bVj() {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    public void bVk() {
        super.bVk();
        ((FillLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.dH(Boolean.valueOf(true))});
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    public void dw(List list0) {
        if(list0 == null) {
            Intrinsics.erq();
        }
        for(Object object0: list0) {
            this.gZT.put(((Fill)object0).getId(), ((Fill)object0));
        }
        this.bVj();
    }

    public final String getLayerId() {
    }
}

