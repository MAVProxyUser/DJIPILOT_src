package com.dji.mapkit.map.mapbox.annotation;

import android.text.TextUtils;
import com.dji.mapkit.core.models.annotations.DJIPolyline;
import com.dji.mapkit.core.models.annotations.DJIPolylineOptions;
import com.dji.mapkit.map.mapbox.annotation.options.PolylineDescriptor;
import com.dji.mapkit.map.mapbox.controller.CustomLineManager;
import com.dji.mapkit.map.mapbox.controller.LayerManager;
import com.dji.mapkit.map.mapbox.plugin.Line;
import com.mapbox.mapboxsdk.maps.Style;
import java.util.List;

public final class MapboxPolyline implements DJIPolyline {
    private Style gYR;
    private LayerManager gYS;
    private Line gYW;
    private CustomLineManager gZc;
    private PolylineDescriptor gZd;
    private DJIPolylineOptions gZe;

    public MapboxPolyline(Style style0, LayerManager layerManager0, CustomLineManager customLineManager0, Line line0, PolylineDescriptor polylineDescriptor0, DJIPolylineOptions dJIPolylineOptions0) {
    }

    public final void Kkkkkkkkkkkkkkkkkk(int v, boolean z) {
        if(this.gZd.getColor() == v) {
            return;
        }
        this.gZd.setColor(v);
        String s = AnnotationUtilsKt.yD(v);
        if(TextUtils.equals(this.gYW.bWt(), s)) {
            return;
        }
        this.gYW.nH(s);
        if(z) {
            this.gZc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gYW);
            return;
        }
        this.gZc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gYW);
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolyline
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPolylineOptions dJIPolylineOptions0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Style style0) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolyline
    public DJIPolylineOptions bRs() {
    }

    public final void bUW() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolyline
    public float getWidth() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolyline
    public float getZIndex() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolyline
    public void remove() {
    }

    public final void remove(boolean z) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolyline
    public void setColor(int v) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolyline
    public void setPoints(List list0) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolyline
    public void setWidth(float f) {
        if(this.gZd.getWidth() == f) {
            return;
        }
        this.gZd.setWidth(f);
        this.gYW.Illlllllllllllll(Float.valueOf(f * 0.4f));
        this.gZc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gYW);
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolyline
    public void setZIndex(float f) {
        if(this.gZe.getZIndex() == f) {
            return;
        }
        this.gZe.aE(f);
        this.gZc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gYW);
        this.bUW();
    }
}

