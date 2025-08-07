package com.dji.mapkit.map.mapbox.controller;

import com.dji.mapkit.map.mapbox.plugin.Annotation;
import com.dji.mapkit.map.mapbox.plugin.Symbol;
import com.dji.mapkit.map.mapbox.plugin.SymbolManager;
import com.mapbox.mapboxsdk.maps.MapView;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Style;
import com.mapbox.mapboxsdk.style.layers.Layer;
import com.mapbox.mapboxsdk.style.layers.SymbolLayer;
import com.mapbox.mapboxsdk.style.sources.GeoJsonSource;
import com.mapbox.mapboxsdk.style.sources.Source;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class CustomSymbolManager extends SymbolManager {
    private GeoJsonSource gZh;
    private final String layerId;

    public CustomSymbolManager(MapView mapView0, MapboxMap mapboxMap0, Style style0, String s) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(mapView0, "mapView");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(mapboxMap0, "mapboxMap");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(style0, "style");
        super(mapView0, mapboxMap0, style0, s);
        Layer layer0 = this.gZY;
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(layer0, "layer");
        String s1 = ((SymbolLayer)layer0).getId();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(s1, "layer.id");
        this.layerId = s1;
        int v = StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.layerId, '-', 0, false, 6, null);
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("mapbox-android-symbol-source-");
        String s2 = this.layerId;
        if(s2 != null) {
            String s3 = s2.substring(v + 1);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s3, "(this as java.lang.String).substring(startIndex)");
            stringBuilder0.append(s3);
            Source source0 = style0.qu(stringBuilder0.toString());
            if(source0 != null) {
                this.gZh = (GeoJsonSource)source0;
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.mapbox.mapboxsdk.style.sources.GeoJsonSource");
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Symbol symbol0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeoJsonSource geoJsonSource0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(geoJsonSource0, "<set-?>");
        this.gZh = geoJsonSource0;
    }

    public final GeoJsonSource bVi() {
    }

    private final void bVj() {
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

