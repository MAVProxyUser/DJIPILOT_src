package com.dji.mapkit.map.mapbox.plugin;

import android.graphics.PointF;
import com.google.gson.JsonObject;
import com.mapbox.android.gestures.MoveDistancesObject;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.maps.Projection;
import com.mapbox.mapboxsdk.utils.ColorUtils;

public class Symbol extends Annotation {
    private final AnnotationManager hac;

    Symbol(long v, AnnotationManager annotationManager0, JsonObject jsonObject0, Point point0) {
    }

    public void IIl(Float float0) {
    }

    public void IIll(Float float0) {
    }

    public void IIlll(Float float0) {
    }

    public void IIllll(Float float0) {
    }

    public void IIlllll(Float float0) {
        this.gZS.addProperty("icon-opacity", float0);
    }

    public void IIllllll(Float float0) {
    }

    public void IIlllllll(Float float0) {
    }

    public void IIllllllll(Float float0) {
    }

    public void IIlllllllll(Float float0) {
    }

    public void Il(Float float0) {
    }

    public void Ill(Float float0) {
    }

    public void Illl(Float float0) {
        this.gZS.addProperty("icon-size", float0);
    }

    public void Illll(Float float0) {
    }

    public void O0000000000(Float float0) {
    }

    public void Wwwwwwwwwwwwwwww(String[] arr_s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwww(PointF pointF0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwww(PointF pointF0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.Annotation
    Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Projection projection0, MoveDistancesObject moveDistancesObject0, float f, float f1) {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.Annotation
    void bVE() {
    }

    public LatLng bVK() {
    }

    public Float bWH() {
    }

    public Float bWI() {
        return this.gZS.get("icon-size").getAsFloat();
    }

    public String bWJ() {
        return this.gZS.get("icon-image").getAsString();
    }

    public Float bWK() {
    }

    public PointF bWL() {
    }

    public String bWM() {
        return this.gZS.get("icon-anchor").getAsString();
    }

    public String bWN() {
    }

    public String[] bWO() {
    }

    public Float bWP() {
    }

    public Float bWQ() {
    }

    public Float bWR() {
    }

    public String bWS() {
    }

    public Float bWT() {
    }

    public String bWU() {
    }

    public Float bWV() {
    }

    public String bWW() {
    }

    public PointF bWX() {
    }

    public Float bWY() {
    }

    public int bWZ() {
    }

    public String bXa() {
        return this.gZS.get("icon-color").getAsString();
    }

    public int bXb() {
        return ColorUtils.sp(this.gZS.get("icon-halo-color").getAsString());
    }

    public String bXc() {
    }

    public Float bXd() {
        return this.gZS.get("icon-halo-width").getAsFloat();
    }

    public Float bXe() {
    }

    public Float bXf() {
    }

    public int bXg() {
        return ColorUtils.sp(this.gZS.get("text-color").getAsString());
    }

    public int bXh() {
        return ColorUtils.sp(this.gZS.get("text-halo-color").getAsString());
    }

    public String bXi() {
        return this.gZS.get("text-halo-color").getAsString();
    }

    public Float bXj() {
    }

    public Float bXk() {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.Annotation
    String getName() {
        return "Symbol";
    }

    public String getTextColor() {
    }

    public void nO(String s) {
        this.gZS.addProperty("icon-image", s);
    }

    public void nP(String s) {
    }

    public void nQ(String s) {
    }

    public void nR(String s) {
    }

    public void nS(String s) {
    }

    public void nT(String s) {
    }

    public void nU(String s) {
    }

    public void nV(String s) {
        this.gZS.addProperty("icon-halo-color", s);
    }

    public void nW(String s) {
        this.gZS.addProperty("text-halo-color", s);
    }

    public void setTextColor(int v) {
    }

    public void setTextColor(String s) {
    }

    public void yO(int v) {
    }

    public void yP(int v) {
    }

    public void yQ(int v) {
    }
}

