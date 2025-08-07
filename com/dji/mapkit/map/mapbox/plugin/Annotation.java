package com.dji.mapkit.map.mapbox.plugin;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mapbox.android.gestures.MoveDistancesObject;
import com.mapbox.geojson.Geometry;
import com.mapbox.mapboxsdk.maps.Projection;

public abstract class Annotation {
    static final String ID_KEY;
    static final String gZR;
    protected JsonObject gZS;
    protected Geometry geometry;
    private boolean isDraggable;

    Annotation(long v, JsonObject jsonObject0, Geometry geometry0) {
    }

    abstract Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Projection arg1, MoveDistancesObject arg2, float arg3, float arg4);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonElement jsonElement0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
    }

    public Geometry bVB() {
        Geometry geometry0 = this.geometry;
        if(geometry0 != null) {
            return geometry0;
        }
        throw new IllegalStateException();
    }

    public JsonObject bVC() {
    }

    public JsonElement bVD() {
    }

    abstract void bVE();

    @Override
    public boolean equals(Object object0) {
    }

    public long getId() {
    }

    abstract String getName();

    @Override
    public int hashCode() {
    }

    public boolean isDraggable() {
    }

    public void setDraggable(boolean z) {
    }

    @Override
    public String toString() {
        return this.getName() + "{geometry=" + this.geometry + ", properties=" + this.gZS + ", isDraggable=" + this.isDraggable + '}';
    }
}

