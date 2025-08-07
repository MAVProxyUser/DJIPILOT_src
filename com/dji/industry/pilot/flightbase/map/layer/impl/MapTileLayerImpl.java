package com.dji.industry.pilot.flightbase.map.layer.impl;

import android.os.Bundle;
import com.amap.api.maps.model.TileOverlay;
import com.amap.api.maps.model.UrlTileProvider;
import com.dji.industry.pilot.flightbase.map.layer.MapTileLayer;
import com.dji.mapkit.amap.map.AMapDelegate;
import com.dji.mapkit.core.maps.DJIMap;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import dji.keysdk.DJIKey;
import java.net.URL;

public class MapTileLayerImpl implements MapTileLayer {
    private DJIMap dAa;
    private int dGa;
    private static final int dJt;
    private String dJu;
    private TileOverlay dJv;
    private boolean mEnable;

    public MapTileLayerImpl(String s, int v, boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.MapViewLayer
    public void Wwwwwwwwwwww(Bundle bundle0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapTileLayerImpl mapTileLayerImpl0) {
        return mapTileLayerImpl0.dGa;
    }

    private TileOverlay Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AMapDelegate aMapDelegate0) {

        class com.dji.industry.pilot.flightbase.map.layer.impl.MapTileLayerImpl.1 extends UrlTileProvider {
            final MapTileLayerImpl dJw;

            com.dji.industry.pilot.flightbase.map.layer.impl.MapTileLayerImpl.1(int v, int v1) {
                MapTileLayerImpl.this = mapTileLayerImpl0;
                super(v, v1);
            }

            @Override  // com.amap.api.maps.model.UrlTileProvider
            public URL getTileUrl(int v, int v1, int v2) {
            }
        }

    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapTileLayerImpl mapTileLayerImpl0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.PilotMapView$OnMapClickListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap$OnMarkerClickListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    private void ayW() {
        if((this.mEnable) && this.dGa == 4) {
            DJIMap dJIMap0 = this.dAa;
            if((dJIMap0 instanceof AMapDelegate)) {
                this.dJv = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((AMapDelegate)dJIMap0));
            }
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.MapViewLayer
    public void dO(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.MapTileLayer
    public void dQ(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.MapViewLayer
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMapView$OnDJIMapReadyCallback
    public void onDJIMapReady(DJIMap dJIMap0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.MapViewLayer
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.MapTileLayer
    public void setMapType(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

