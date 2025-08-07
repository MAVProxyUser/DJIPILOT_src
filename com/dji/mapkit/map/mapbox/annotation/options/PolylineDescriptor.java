package com.dji.mapkit.map.mapbox.annotation.options;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class PolylineDescriptor {
    private int color;
    private List points;
    private float width;

    public PolylineDescriptor(List list0, float f, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(list0, "points");
        super();
        this.points = list0;
        this.width = f;
        this.color = v;
    }

    public static PolylineDescriptor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PolylineDescriptor polylineDescriptor0, List list0, float f, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            list0 = polylineDescriptor0.points;
        }
        if((v1 & 2) != 0) {
            f = polylineDescriptor0.width;
        }
        if((v1 & 4) != 0) {
            v = polylineDescriptor0.color;
        }
        return polylineDescriptor0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, f, v);
    }

    public final PolylineDescriptor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, float f, int v) {
    }

    public final List bVf() {
    }

    public final float bVg() {
        return this.width;
    }

    public final int bVh() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public final int getColor() {
        return this.color;
    }

    public final List getPoints() {
        return this.points;
    }

    public final float getWidth() {
    }

    @Override
    public int hashCode() {
    }

    public final void setColor(int v) {
    }

    public final void setPoints(List list0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(list0, "<set-?>");
        this.points = list0;
    }

    public final void setWidth(float f) {
    }

    @Override
    public String toString() {
    }
}

