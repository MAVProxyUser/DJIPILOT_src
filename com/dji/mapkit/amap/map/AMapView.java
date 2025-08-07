package com.dji.mapkit.amap.map;

import android.content.Context;
import com.amap.api.maps.TextureMapView;
import com.dji.mapkit.core.maps.DJIMapView.OnDJIMapReadyCallback;
import com.dji.mapkit.core.maps.DJIMapViewInternal;

public class AMapView extends TextureMapView implements DJIMapViewInternal {
    public AMapView(Context context0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMapViewInternal
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDJIMapReadyCallback dJIMapView$OnDJIMapReadyCallback0) {
        AMapDelegate aMapDelegate0 = new AMapDelegate(this.getMap());
        aMapDelegate0.setMapType(1);
        dJIMapView$OnDJIMapReadyCallback0.onDJIMapReady(aMapDelegate0);
    }

    @Override  // com.dji.mapkit.core.maps.DJIMapViewInternal
    public void onStart() {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMapViewInternal
    public void onStop() {
    }
}

