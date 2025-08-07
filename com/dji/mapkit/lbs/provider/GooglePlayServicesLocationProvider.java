package com.dji.mapkit.lbs.provider;

import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.lbs.DJILocationLog;
import com.dji.mapkit.lbs.listener.FallbackListener;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationSettingsResult;
import java.lang.ref.WeakReference;

public class GooglePlayServicesLocationProvider extends LocationProvider implements SourceListener {
    private final WeakReference gXY;
    private boolean gYv;
    private boolean gYw;
    private int gYx;
    private GooglePlayServicesLocationSource gYy;

    GooglePlayServicesLocationProvider(FallbackListener fallbackListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Status status0) {
    }

    @Override  // com.dji.mapkit.lbs.provider.GooglePlayServicesLocationSource$SourceListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationSettingsResult locationSettingsResult0) {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void bTT() {
    }

    private GooglePlayServicesLocationSource bUA() {
    }

    boolean bUy() {
        if(this.bUA().bUH()) {
            Location location0 = this.bUA().getLastLocation();
            if(location0 != null) {
                DJILocationLog.LOGI("LastKnownLocation is available.");
                this.onLocationChanged(location0);
                return true;
            }
            DJILocationLog.LOGI("LastKnownLocation is not available.");
            return false;
        }
        DJILocationLog.LOGI("LastKnownLocation is not available.");
        return false;
    }

    void bUz() {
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
    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    @Override  // com.dji.mapkit.lbs.provider.GooglePlayServicesLocationSource$SourceListener
    public void onConnected(Bundle bundle0) {
    }

    @Override  // com.dji.mapkit.lbs.provider.GooglePlayServicesLocationSource$SourceListener
    public void onConnectionFailed(ConnectionResult connectionResult0) {
        DJILocationLog.LOGI("GoogleApiClient connection is failed.");
        this.yA(5);
    }

    @Override  // com.dji.mapkit.lbs.provider.GooglePlayServicesLocationSource$SourceListener
    public void onConnectionSuspended(int v) {
        if(!this.bTb().bTF().bTj() && this.gYx < this.bTb().bTF().bTl()) {
            DJILocationLog.LOGI("GoogleApiClient connection is suspended, try to connect again.");
            ++this.gYx;
            this.bUA().bUC();
            return;
        }
        DJILocationLog.LOGI("GoogleApiClient connection is suspended, calling fail...");
        this.yA(5);
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void onDestroy() {
    }

    @Override  // com.dji.mapkit.lbs.provider.GooglePlayServicesLocationSource$SourceListener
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
            this.bUI().onProcessTypeChanged(2);
        }
        if(this.bUA().bUB()) {
            DJILocationLog.LOGI("Requesting location update...");
            this.bUA().requestLocationUpdate();
            return;
        }
        DJILocationLog.LOGI("Tried to requestLocationUpdate, but GoogleApiClient wasn\'t connected. Trying to connect...");
        this.gYw = true;
        this.bUA().bUC();
    }

    void yA(int v) {
    }

    void yC(int v) {
        if(this.bTb().bTF().bTA()) {
            this.yA(v);
            return;
        }
        DJILocationLog.LOGE("Even though settingsApi failed, configuration requires moving on.So requesting location update...");
        if(this.bUA().bUB()) {
            this.requestLocationUpdate();
            return;
        }
        DJILocationLog.LOGE("GoogleApiClient is not connected. Aborting...");
        this.yA(v);
    }
}

