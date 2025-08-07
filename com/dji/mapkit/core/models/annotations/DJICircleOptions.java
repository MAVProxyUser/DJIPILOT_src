package com.dji.mapkit.core.models.annotations;

import com.dji.mapkit.core.models.DJILatLng;

public class DJICircleOptions {
    private float alpha;
    private int fillColor;
    private DJILatLng gUF;
    private double radius;
    private int strokeColor;
    private float strokeWidth;
    private float zIndex;

    public DJICircleOptions Kkkkkk(DJILatLng dJILatLng0) {
        this.gUF = dJILatLng0;
        return this;
    }

    public DJICircleOptions Wwwwww(double f) {
    }

    public DJICircleOptions at(float f) {
        this.zIndex = f;
        return this;
    }

    public DJICircleOptions au(float f) {
    }

    public DJICircleOptions av(float f) {
        this.alpha = f;
        return this;
    }

    public DJILatLng bRq() {
        return this.gUF;
    }

    public float getAlpha() {
    }

    public int getFillColor() {
        return this.fillColor;
    }

    public double getRadius() {
    }

    public int getStrokeColor() {
    }

    public float getStrokeWidth() {
    }

    public float getZIndex() {
    }

    public DJICircleOptions ym(int v) {
    }

    public DJICircleOptions yn(int v) {
    }
}

