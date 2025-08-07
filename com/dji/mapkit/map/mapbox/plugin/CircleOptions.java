package com.dji.mapkit.map.mapbox.plugin;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Point;
import com.mapbox.mapboxsdk.geometry.LatLng;

public class CircleOptions extends Options {
    static final String haA;
    private static final String haB;
    private JsonElement hal;
    private Point ham;
    private Float han;
    private String hao;
    private Float hap;
    private Float haq;
    private Float har;
    private String has;
    private Float hat;
    static final String hau;
    static final String hav;
    static final String haw;
    static final String hax;
    static final String hay;
    static final String haz;
    private boolean isDraggable;

    public CircleOptions Illlllllllllllllllll(Float float0) {
        this.hat = float0;
        return this;
    }

    public CircleOptions Illllllllllllllllllll(Float float0) {
    }

    public CircleOptions Illlllllllllllllllllll(Float float0) {
        this.haq = float0;
        return this;
    }

    public CircleOptions Illllllllllllllllllllll(Float float0) {
        this.hap = float0;
        return this;
    }

    public CircleOptions Illlllllllllllllllllllll(Float float0) {
    }

    public CircleOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
        this.ham = Point.fromLngLat(latLng0.getLongitude(), latLng0.getLatitude());
        return this;
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.Options
    Annotation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, AnnotationManager annotationManager0) {
    }

    public CircleOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonElement jsonElement0) {
    }

    static CircleOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Feature feature0) {
    }

    Circle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, AnnotationManager annotationManager0) {
        if(this.ham != null) {
            JsonObject jsonObject0 = new JsonObject();
            jsonObject0.addProperty("circle-radius", this.han);
            jsonObject0.addProperty("circle-color", this.hao);
            jsonObject0.addProperty("circle-blur", this.hap);
            jsonObject0.addProperty("circle-opacity", this.haq);
            jsonObject0.addProperty("circle-stroke-width", this.har);
            jsonObject0.addProperty("circle-stroke-color", this.has);
            jsonObject0.addProperty("circle-stroke-opacity", this.hat);
            Circle circle0 = new Circle(v, annotationManager0, jsonObject0, this.ham);
            circle0.setDraggable(this.isDraggable);
            circle0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hal);
            return circle0;
        }
        throw new RuntimeException("geometry field is required");
    }

    public CircleOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
    }

    public boolean bSz() {
        return this.isDraggable;
    }

    public JsonElement bVD() {
    }

    public LatLng bVK() {
        return this.ham == null ? null : new LatLng(this.ham.latitude(), this.ham.longitude());
    }

    public Float bVL() {
    }

    public String bVN() {
    }

    public Float bVO() {
    }

    public Float bVP() {
    }

    public Float bVQ() {
    }

    public String bVS() {
    }

    public Float bVT() {
    }

    public Point bWb() {
    }

    public CircleOptions mu(boolean z) {
    }

    public CircleOptions nx(String s) {
    }

    public CircleOptions ny(String s) {
    }
}

