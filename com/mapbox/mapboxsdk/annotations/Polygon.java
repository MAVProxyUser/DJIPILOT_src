package com.mapbox.mapboxsdk.annotations;

import java.util.ArrayList;
import java.util.List;

public final class Polygon extends BasePointCollection {
    private int fillColor;
    private List holes;
    private int strokeColor;

    void dH(List list0) {
    }

    public int getFillColor() {
        return this.fillColor;
    }

    public List getHoles() {
    }

    public int getStrokeColor() {
        return this.strokeColor;
    }

    public void setFillColor(int v) {
    }

    public void setHoles(List list0) {
        this.holes = new ArrayList(list0);
        this.update();
    }

    public void setStrokeColor(int v) {
        this.strokeColor = v;
        this.update();
    }

    @Override  // com.mapbox.mapboxsdk.annotations.BasePointCollection
    void update() {
    }
}

