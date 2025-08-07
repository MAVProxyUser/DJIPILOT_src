package com.dji.mapkit.map.mapbox.plugin;

import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.mapbox.android.gestures.MoveDistancesObject;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.LineString;
import com.mapbox.mapboxsdk.maps.Projection;
import java.util.List;

public class Line extends Annotation {
    private final AnnotationManager hac;

    public Line(long v, AnnotationManager annotationManager0, JsonObject jsonObject0, LineString lineString0) {
        super(v, jsonObject0, lineString0);
        this.hac = annotationManager0;
    }

    public void Illllllllllll(Float float0) {
    }

    public void Illlllllllllll(Float float0) {
    }

    public void Illllllllllllll(Float float0) {
    }

    public void Illlllllllllllll(Float float0) {
    }

    public void Illllllllllllllll(Float float0) {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.Annotation
    Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Projection projection0, MoveDistancesObject moveDistancesObject0, float f, float f1) {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.Annotation
    void bVE() {
        if(!(this.gZS.get("line-join") instanceof JsonNull)) {
            this.hac.np("line-join");
        }
        if(!(this.gZS.get("line-opacity") instanceof JsonNull)) {
            this.hac.np("line-opacity");
        }
        if(!(this.gZS.get("line-color") instanceof JsonNull)) {
            this.hac.np("line-color");
        }
        if(!(this.gZS.get("line-width") instanceof JsonNull)) {
            this.hac.np("line-width");
        }
        if(!(this.gZS.get("line-gap-width") instanceof JsonNull)) {
            this.hac.np("line-gap-width");
        }
        if(!(this.gZS.get("line-offset") instanceof JsonNull)) {
            this.hac.np("line-offset");
        }
        if(!(this.gZS.get("line-blur") instanceof JsonNull)) {
            this.hac.np("line-blur");
        }
        if(!(this.gZS.get("line-pattern") instanceof JsonNull)) {
            this.hac.np("line-pattern");
        }
    }

    public List bWe() {
    }

    public String bWq() {
    }

    public Float bWr() {
    }

    public int bWs() {
    }

    public String bWt() {
    }

    public Float bWu() {
    }

    public Float bWv() {
    }

    public Float bWw() {
        return this.gZS.get("line-offset").getAsFloat();
    }

    public Float bWx() {
    }

    public String bWy() {
    }

    public void dz(List list0) {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.Annotation
    String getName() {
    }

    public void nG(String s) {
        this.gZS.addProperty("line-join", s);
    }

    public void nH(String s) {
        this.gZS.addProperty("line-color", s);
    }

    public void nI(String s) {
    }

    public void yN(int v) {
    }
}

