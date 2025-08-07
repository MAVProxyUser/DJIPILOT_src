package com.dji.mapkit.map.mapbox.plugin;

import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.mapbox.android.gestures.MoveDistancesObject;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.maps.Projection;

public class Circle extends Annotation {
    private final AnnotationManager hac;

    Circle(long v, AnnotationManager annotationManager0, JsonObject jsonObject0, Point point0) {
    }

    public void Illllllllllllllllllllllll(Float float0) {
    }

    public void Illlllllllllllllllllllllll(Float float0) {
    }

    public void Illllllllllllllllllllllllll(Float float0) {
    }

    public void Illlllllllllllllllllllllllll(Float float0) {
        this.gZS.addProperty("circle-blur", float0);
    }

    public void Illllllllllllllllllllllllllll(Float float0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.Annotation
    Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Projection projection0, MoveDistancesObject moveDistancesObject0, float f, float f1) {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.Annotation
    void bVE() {
        if(!(this.gZS.get("circle-radius") instanceof JsonNull)) {
            this.hac.np("circle-radius");
        }
        if(!(this.gZS.get("circle-color") instanceof JsonNull)) {
            this.hac.np("circle-color");
        }
        if(!(this.gZS.get("circle-blur") instanceof JsonNull)) {
            this.hac.np("circle-blur");
        }
        if(!(this.gZS.get("circle-opacity") instanceof JsonNull)) {
            this.hac.np("circle-opacity");
        }
        if(!(this.gZS.get("circle-stroke-width") instanceof JsonNull)) {
            this.hac.np("circle-stroke-width");
        }
        if(!(this.gZS.get("circle-stroke-color") instanceof JsonNull)) {
            this.hac.np("circle-stroke-color");
        }
        if(!(this.gZS.get("circle-stroke-opacity") instanceof JsonNull)) {
            this.hac.np("circle-stroke-opacity");
        }
    }

    public LatLng bVK() {
        return new LatLng(((Point)this.geometry).latitude(), ((Point)this.geometry).longitude());
    }

    public Float bVL() {
    }

    public int bVM() {
    }

    public String bVN() {
    }

    public Float bVO() {
    }

    public Float bVP() {
    }

    public Float bVQ() {
    }

    public int bVR() {
    }

    public String bVS() {
        return this.gZS.get("circle-stroke-color").getAsString();
    }

    public Float bVT() {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.Annotation
    String getName() {
        return "Circle";
    }

    public void nr(String s) {
    }

    public void ns(String s) {
    }

    public void yK(int v) {
    }

    public void yL(int v) {
    }
}

