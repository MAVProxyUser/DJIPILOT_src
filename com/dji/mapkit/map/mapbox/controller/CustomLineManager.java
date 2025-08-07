package com.dji.mapkit.map.mapbox.controller;

import com.dji.mapkit.map.mapbox.plugin.Annotation;
import com.dji.mapkit.map.mapbox.plugin.Line;
import com.dji.mapkit.map.mapbox.plugin.LineManager;
import com.dji.mapkit.map.mapbox.plugin.LineOptions;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.mapboxsdk.maps.MapView;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Style;
import com.mapbox.mapboxsdk.style.sources.GeoJsonSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public class CustomLineManager extends LineManager {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }
    }

    private GeoJsonSource gZh;
    private static final String gZi;
    private static final String gZj;
    private static final String gZk;
    public static final Companion gZl;
    private final String layerId;

    static {
    }

    public CustomLineManager(MapView mapView0, MapboxMap mapboxMap0, Style style0, String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Line line0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(line0, "annotation");
        this.gZT.put(line0.getId(), line0);
        this.bVj();
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Line line0) {
    }

    private final Line Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, LineOptions lineOptions0, LineManager lineManager0) {
    }

    public final Line Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineOptions lineOptions0) {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Line line0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(line0, "annotation");
        this.gZT.remove(line0.getId());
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
            Feature feature0 = Feature.fromGeometry(((Line)object0).bVB(), ((Line)object0).bVC());
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(feature0, "Feature.fromGeometry(t.geometry, t.feature)");
            list0.add(feature0);
        }
        this.gZh.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureCollection.fromFeatures(list0));
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    public void dw(List list0) {
    }

    public final String getLayerId() {
        return this.layerId;
    }
}

