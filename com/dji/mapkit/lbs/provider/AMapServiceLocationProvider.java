package com.dji.mapkit.lbs.provider;

import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.lbs.listener.FallbackListener;
import java.lang.ref.WeakReference;

public class AMapServiceLocationProvider extends LocationProvider implements SourceListener {
    private static final String TAG;
    private final WeakReference gXY;
    private int gXZ;
    private AMapServiceLocationSource gYa;

    static {
    }

    public AMapServiceLocationProvider(FallbackListener fallbackListener0) {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void bTT() {
    }

    private AMapServiceLocationSource bTU() {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void cancel() {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public DJILatLng getLastKnownLocation() {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void lX(boolean z) {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void onDestroy() {
        super.onDestroy();
        this.cancel();
    }

    @Override  // com.dji.mapkit.lbs.provider.AMapServiceLocationSource$SourceListener
    public void onLocationChanged(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void onPause() {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void onResume() {
    }

    void yA(int v) {
    }

    @Override  // com.dji.mapkit.lbs.provider.AMapServiceLocationSource$SourceListener
    public void yz(int v) {
    }
}

