package com.dji.mapkit.map.mapbox.annotation;

import android.content.Context;
import com.dji.mapkit.core.models.DJIBitmapDescriptor;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import com.dji.mapkit.core.models.annotations.DJIMarkerOptions;
import com.dji.mapkit.map.mapbox.annotation.options.MarkerDescriptor;
import com.dji.mapkit.map.mapbox.controller.LayerManager;
import com.dji.mapkit.map.mapbox.plugin.Symbol;
import com.dji.mapkit.map.mapbox.plugin.SymbolManager;
import com.mapbox.geojson.Point;
import com.mapbox.mapboxsdk.maps.Style;
import kotlin.jvm.internal.Intrinsics;

public final class MapboxMarker extends DJIMarker {
    private final Context context;
    private DJIMarkerOptions gUK;
    private Style gYR;
    private LayerManager gYS;
    private SymbolManager gYY;
    private Symbol gYZ;
    private MarkerDescriptor gZa;

    public MapboxMarker(Context context0, Style style0, LayerManager layerManager0, SymbolManager symbolManager0, Symbol symbol0, DJIMarkerOptions dJIMarkerOptions0, MarkerDescriptor markerDescriptor0) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void Kkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(dJILatLng0, "latLng");
        this.gUI = dJILatLng0;
        if(this.isVisible()) {
            Symbol symbol0 = this.gYZ;
            if(symbol0 != null) {
                symbol0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point.fromLngLat(dJILatLng0.longitude, dJILatLng0.latitude, dJILatLng0.altitude));
                this.gYY.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gYZ);
            }
        }
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIBitmapDescriptor dJIBitmapDescriptor0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Style style0) {
    }

    public final void bUW() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public String getTitle() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void hideInfoWindow() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public boolean isDraggable() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public boolean isInfoWindowShown() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public boolean isVisible() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void remove() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void setAnchor(float f, float f1) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void setDraggable(boolean z) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void setRotation(float f) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void setTitle(String s) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void setVisible(boolean z) {
        if(this.isVisible() == z) {
            return;
        }
        this.gZa.setVisible(z);
        if(z) {
            this.bUW();
            return;
        }
        Symbol symbol0 = this.gYZ;
        if(symbol0 != null) {
            this.gYY.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(symbol0);
        }
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void showInfoWindow() {
    }
}

