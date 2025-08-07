package com.mapbox.mapboxsdk.location;

import android.graphics.Bitmap;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Point;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.maps.Style;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import com.mapbox.mapboxsdk.style.layers.Layer;
import com.mapbox.mapboxsdk.style.layers.PropertyFactory;
import com.mapbox.mapboxsdk.style.layers.PropertyValue;
import com.mapbox.mapboxsdk.style.sources.GeoJsonSource;
import com.mapbox.mapboxsdk.utils.ColorUtils;
import java.util.Set;

final class SymbolLocationLayerRenderer implements LocationLayerRenderer {
    private Style gYR;
    private final LayerSourceProvider ibl;
    private final Set ifG;
    private Feature ifH;
    private GeoJsonSource ifI;

    SymbolLocationLayerRenderer(LayerSourceProvider layerSourceProvider0, LayerFeatureProvider layerFeatureProvider0, boolean z) {
    }

    private void Illllllllllllllllllllllllllll(double f) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Kkkkk(double f) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Kkkkkk(double f) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Kkkkkkkkkkkkkkk(int v, boolean z) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void QQOOOOOO(Float float0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void QQOOOOOOO(Float float0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void QQOOOOOOOO(Float float0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("mapbox-property-gps-bearing", float0.floatValue());
    }

    private void Wwwwwww(String s, boolean z) {
        Layer layer0 = this.gYR.qs(s);
        if(layer0 != null) {
            String s1 = "visible";
            if(!((String)layer0.czc().value).equals((z ? "visible" : "none"))) {
                PropertyValue[] arr_propertyValue = new PropertyValue[1];
                if(!z) {
                    s1 = "none";
                }
                arr_propertyValue[0] = PropertyFactory.qc(s1);
                layer0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_propertyValue);
            }
        }
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwww(boolean z, int v) {
        this.ifH.addBooleanProperty("mapbox-property-location-stale", Boolean.valueOf(((boolean)(((int)z)))));
        this.ctg();
        if(v != 8) {
            this.Wwwwwww("mapbox-location-accuracy-layer", ((boolean)(((int)z) ^ 1)));
        }
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwwwww(float f, int v) {
        this.ifH.addNumberProperty("mapbox-property-accuracy-alpha", Float.valueOf(f));
        this.ifH.addStringProperty("mapbox-property-accuracy-color", ColorUtils.Cm(v));
        this.ctg();
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, String s4) {
        this.ifH.addStringProperty("mapbox-property-foreground-icon", s);
        this.ifH.addStringProperty("mapbox-property-background-icon", s2);
        this.ifH.addStringProperty("mapbox-property-foreground-stale-icon", s1);
        this.ifH.addStringProperty("mapbox-property-background-stale-icon", s3);
        this.ifH.addStringProperty("mapbox-property-shadow-icon", s4);
        this.ctg();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point.fromLngLat(latLng0.getLongitude(), latLng0.getLatitude()));
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Style style0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0, String s) {
        this.gYR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(layer0, s);
        String s1 = layer0.getId();
        this.ifG.add(s1);
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, Float float0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Bitmap bitmap0, Bitmap bitmap1, Bitmap bitmap2, Bitmap bitmap3, Bitmap bitmap4, Bitmap bitmap5) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponentOptions locationComponentOptions0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponentPositionManager locationComponentPositionManager0) {
    }

    private void Zzzzzzzz(String s, String s1) {
    }

    private void bs(float f) {
    }

    private void bt(float f) {
        this.ifH.addNumberProperty("mapbox-property-accuracy-radius", Float.valueOf(f));
        this.ctg();
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void cqz() {
    }

    private void ctd() {
    }

    private void cte() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ibl.cqE(), "mapbox-location-accuracy-layer");
    }

    private void ctf() {
    }

    private void ctg() {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void hide() {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void nh(boolean z) {
    }
}

