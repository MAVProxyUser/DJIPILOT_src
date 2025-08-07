package com.dji.mapkit.map.mapbox.plugin;

import com.mapbox.geojson.FeatureCollection;
import com.mapbox.mapboxsdk.maps.MapView;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Style;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import com.mapbox.mapboxsdk.style.layers.CircleLayer;
import com.mapbox.mapboxsdk.style.layers.PropertyFactory;
import com.mapbox.mapboxsdk.style.layers.PropertyValue;
import com.mapbox.mapboxsdk.style.sources.GeoJsonOptions;
import java.util.List;

public class CircleManager extends AnnotationManager {
    private static final String hah;
    private static final String hai;
    private static final String haj;
    private static final String hak;

    public CircleManager(MapView mapView0, MapboxMap mapboxMap0, Style style0) {
    }

    CircleManager(MapView mapView0, MapboxMap mapboxMap0, Style style0, CoreElementProvider coreElementProvider0, String s, GeoJsonOptions geoJsonOptions0) {
    }

    public CircleManager(MapView mapView0, MapboxMap mapboxMap0, Style style0, String s) {
    }

    public CircleManager(MapView mapView0, MapboxMap mapboxMap0, Style style0, String s, GeoJsonOptions geoJsonOptions0) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureCollection featureCollection0) {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float[] arr_float) {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    String bVI() {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    void bVJ() {
    }

    public Float[] bVW() {
        return (Float[])((CircleLayer)this.gZY).cxT().value;
    }

    public String bVX() {
    }

    public String bVY() {
    }

    public String bVZ() {
        return (String)((CircleLayer)this.gZY).cxX().value;
    }

    public Expression bWa() {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    protected void nq(String s) {
    }

    public List nt(String s) {
    }

    public void nu(String s) {
    }

    public void nv(String s) {
    }

    public void nw(String s) {
        PropertyValue propertyValue0 = PropertyFactory.rE(s);
        this.gZV.put("circle-pitch-alignment", propertyValue0);
        ((CircleLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{propertyValue0});
    }
}

