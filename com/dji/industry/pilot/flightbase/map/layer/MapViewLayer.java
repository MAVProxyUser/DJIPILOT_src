package com.dji.industry.pilot.flightbase.map.layer;

import android.os.Bundle;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.map.PilotMapView.OnMapClickListener;
import com.dji.mapkit.core.maps.DJIMap.OnMarkerClickListener;
import com.dji.mapkit.core.maps.DJIMapView.OnDJIMapReadyCallback;

public interface MapViewLayer extends KeyView, OnMapClickListener, OnMarkerClickListener, OnDJIMapReadyCallback {
    void Wwwwwwwwwwww(Bundle arg1);

    void dO(boolean arg1);

    void onCreate(Bundle arg1);

    void onDestroy();
}

