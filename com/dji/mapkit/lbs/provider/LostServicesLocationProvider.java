package com.dji.mapkit.lbs.provider;

import android.content.Intent;
import android.location.Location;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.lbs.DJILocationLog;
import com.dji.mapkit.lbs.listener.FallbackListener;
import com.mapzen.android.lost.api.LocationSettingsResult;
import com.mapzen.android.lost.api.Status;
import java.lang.ref.WeakReference;

public class LostServicesLocationProvider extends LocationProvider implements SourceListener {
    private final WeakReference gXY;
    private LostServicesLocationSource gYD;
    private boolean gYv;
    private boolean gYw;
    private int gYx;

    LostServicesLocationProvider(FallbackListener fallbackListener0) {
        this.gYv = false;
        this.gYw = true;
        this.gYx = 0;
        this.gXY = new WeakReference(fallbackListener0);
    }

    @Override  // com.dji.mapkit.lbs.provider.LostServicesLocationSource$SourceListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationSettingsResult locationSettingsResult0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Status status0) {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void bTT() {
    }

    private LostServicesLocationSource bUL() {
    }

    boolean bUy() {
    }

    void bUz() {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void cancel() {
        DJILocationLog.LOGI("Cancelling LostServiceLocationProvider...");
        if(this.gYD != null && (this.gYD.bUM())) {
            this.gYD.bUG();
            this.gYD.bUO();
        }
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public DJILatLng getLastKnownLocation() {
        Location location0 = this.bUL().getLastLocation();
        return location0 == null ? null : new DJILatLng(location0.getLatitude(), location0.getLongitude(), location0.getAltitude(), location0.getAccuracy(), location0.getTime(), location0.getElapsedRealtimeNanos());
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void lX(boolean z) {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    @Override  // com.dji.mapkit.lbs.provider.LostServicesLocationSource$SourceListener
    public void onConnected() {
    }

    @Override  // com.dji.mapkit.lbs.provider.LostServicesLocationSource$SourceListener
    public void onConnectionSuspended() {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void onDestroy() {
        super.onDestroy();
        LostServicesLocationSource lostServicesLocationSource0 = this.gYD;
        if(lostServicesLocationSource0 != null) {
            lostServicesLocationSource0.bUP();
        }
    }

    @Override  // com.dji.mapkit.lbs.provider.LostServicesLocationSource$SourceListener
    public void onLocationChanged(Location location0) {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void onPause() {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void onResume() {
    }

    void requestLocationUpdate() {
        if(this.bUI() != null) {
            this.bUI().onProcessTypeChanged(6);
        }
        if(this.bUL().bUM()) {
            DJILocationLog.LOGI("Requesting location update...");
            this.bUL().requestLocationUpdate();
            return;
        }
        DJILocationLog.LOGI("Tried to requestLocationUpdate, but LostApiClient wasn\'t connected. Trying to connect...");
        this.gYw = true;
        this.bUL().bUN();
    }

    void yA(int v) {
    }

    void yC(int v) {
    }
}

