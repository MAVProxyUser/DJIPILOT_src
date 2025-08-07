package com.dji.mapkit.map.mapbox.core;

import android.content.Context;
import android.view.View.OnTouchListener;
import com.dji.mapkit.core.maps.DJIMapView.OnDJIMapReadyCallback;
import com.dji.mapkit.core.maps.DJIMapViewInternal;
import com.mapbox.mapboxsdk.maps.MapView;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.MapboxMapOptions;

public final class MapboxMapView extends MapView implements DJIMapViewInternal {
    private int gTU;
    private View.OnTouchListener gZC;
    private final MapMarkerTouchView gZM;
    private MapboxMap gZy;

    public MapboxMapView(Context context0, MapboxMapOptions mapboxMapOptions0) {
    }

    public static final MapboxMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapView mapboxMapView0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapView mapboxMapView0, MapboxMap mapboxMap0) {
        mapboxMapView0.gZy = mapboxMap0;
    }

    @Override  // com.dji.mapkit.core.maps.DJIMapViewInternal
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDJIMapReadyCallback dJIMapView$OnDJIMapReadyCallback0) {
    }

    public final int getMapType() {
        return this.gTU;
    }

    public final View.OnTouchListener getTouchListener() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.MapView, com.dji.mapkit.core.maps.DJIMapViewInternal
    public void onResume() {
    }

    public final void setMapType(int v) {
    }

    public final void setTouchListener(View.OnTouchListener view$OnTouchListener0) {
    }
}

