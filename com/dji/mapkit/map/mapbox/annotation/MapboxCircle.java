package com.dji.mapkit.map.mapbox.annotation;

import android.text.TextUtils;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJICircle;
import com.dji.mapkit.core.models.annotations.DJICircleOptions;
import com.dji.mapkit.map.mapbox.controller.LayerManager;
import com.dji.mapkit.map.mapbox.plugin.Fill;
import com.dji.mapkit.map.mapbox.plugin.FillManager;
import com.dji.mapkit.map.mapbox.plugin.Line;
import com.dji.mapkit.map.mapbox.plugin.LineManager;
import com.mapbox.mapboxsdk.maps.Style;

public final class MapboxCircle implements DJICircle {
    private Style gYR;
    private LayerManager gYS;
    private FillManager gYT;
    private Fill gYU;
    private LineManager gYV;
    private Line gYW;
    private DJICircleOptions gYX;
    private boolean visible;

    public MapboxCircle(Style style0, LayerManager layerManager0, FillManager fillManager0, Fill fill0, LineManager lineManager0, Line line0, DJICircleOptions dJICircleOptions0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, double f) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJICircle
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, Double double0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Style style0) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJICircle
    public DJILatLng bRq() {
    }

    public final void bUW() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJICircle
    public float getZIndex() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJICircle
    public boolean isVisible() {
        return this.visible;
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJICircle
    public void remove() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJICircle
    public void setFillColor(int v) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJICircle
    public void setStrokeColor(int v) {
        if(this.gYX.getStrokeColor() == v) {
            return;
        }
        this.gYX.ym(v);
        String s = AnnotationUtilsKt.yD(v);
        if(TextUtils.equals(this.gYW.bWt(), s)) {
            return;
        }
        this.gYW.nH(s);
        this.gYV.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gYW);
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJICircle
    public void setVisible(boolean z) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJICircle
    public void setZIndex(float f) {
    }
}

