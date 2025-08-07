package com.dji.industry.pilot.flightbase.map.layer;

import android.graphics.Point;
import android.os.Bundle;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.mapkit.core.maps.DJIMap;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import dji.keysdk.DJIKey;

public abstract class BaseMapViewLayer implements MapViewLayer {
    public DJIMap dAa;
    protected boolean dGb;
    public static final int dHA;
    public static final int dHB;
    public static final int dHC;
    public static final int dHD;
    public static final int dHE;
    public static final int dHF;
    public static final int dHG;
    public static final int dHH;
    public static final int dHI;
    public static final int dHJ;
    public static final int dHK;
    public static final int dHy;
    public static final int dHz;
    protected KeyPresenter drg;

    public DJILatLng Kkkkkkkkkkkkkkkkkkk(float f, float f1) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.MapViewLayer
    public void Wwwwwwwwwwww(Bundle bundle0) {
    }

    public Point Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        if(!this.dGb) {
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIKey0);
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.map.PilotMapView$OnMapClickListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
        return false;
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap$OnMarkerClickListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    protected void ayo() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.MapViewLayer
    public void dO(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.MapViewLayer
    public void onCreate(Bundle bundle0) {
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        if(!this.dGb) {
            this.ayo();
            this.drg.onStart();
        }
    }

    @Override  // com.dji.mapkit.core.maps.DJIMapView$OnDJIMapReadyCallback
    public void onDJIMapReady(DJIMap dJIMap0) {
        this.dAa = dJIMap0;
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.MapViewLayer
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

