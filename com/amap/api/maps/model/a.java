package com.amap.api.maps.model;

import com.amap.api.mapcore.util.du;
import com.autonavi.amap.mapcore.DPoint;
import java.util.Collection;
import java.util.List;

class a {
    private final du a;
    private final int b;
    private List c;
    private List d;

    private a(double f, double f1, double f2, double f3, int v) {
    }

    protected a(du du0) {
    }

    private a(du du0, int v) {
    }

    private void a() {
    }

    private void a(double f, double f1, WeightedLatLng weightedLatLng0) {
    }

    private void a(du du0, Collection collection0) {
    }

    protected Collection a(du du0) {
    }

    protected void a(WeightedLatLng weightedLatLng0) {
        DPoint dPoint0 = weightedLatLng0.getPoint();
        if(this.a.a(dPoint0.x, dPoint0.y)) {
            this.a(dPoint0.x, dPoint0.y, weightedLatLng0);
        }
    }
}

