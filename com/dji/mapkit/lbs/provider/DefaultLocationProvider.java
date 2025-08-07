package com.dji.mapkit.lbs.provider;

import android.location.GpsStatus.Listener;
import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.lbs.DJILocationLog;
import com.dji.mapkit.lbs.helper.continuoustask.ContinuousTask.ContinuousTaskRunner;

public class DefaultLocationProvider extends LocationProvider implements GpsStatus.Listener, LocationListener, ContinuousTaskRunner {
    private static final String TAG;
    private DefaultLocationSource gYe;
    private boolean gYf;
    private String provider;

    static {
    }

    void Wwwwwwwwwwwwwwwwwwwww(Location location0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultLocationSource defaultLocationSource0) {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void bTT() {
    }

    void bTX() {
    }

    long bTY() {
    }

    void bTZ() {
    }

    boolean bUa() {
    }

    protected boolean bUb() {
    }

    protected boolean bUc() {
    }

    private DefaultLocationSource bUd() {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void cancel() {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public DJILatLng getLastKnownLocation() {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void initialize() {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void lX(boolean z) {
        this.nh("gps");
    }

    @Override  // com.dji.mapkit.lbs.helper.continuoustask.ContinuousTask$ContinuousTaskRunner
    public void ng(String s) {
    }

    void nh(String s) {
    }

    void ni(String s) {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void onDestroy() {
    }

    @Override  // android.location.GpsStatus$Listener
    public void onGpsStatusChanged(int v) {
    }

    @Override  // android.location.LocationListener
    public void onLocationChanged(Location location0) {
    }

    void onLocationFailed(int v) {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void onPause() {
    }

    @Override  // android.location.LocationListener
    public void onProviderDisabled(String s) {
    }

    @Override  // android.location.LocationListener
    public void onProviderEnabled(String s) {
    }

    @Override  // com.dji.mapkit.lbs.provider.LocationProvider
    public void onResume() {
        super.onResume();
        this.gYf = false;
        this.bUd().bUk().run();
        if(this.isWaiting()) {
            this.bUd().bUj().resume();
        }
    }

    @Override  // android.location.LocationListener
    public void onStatusChanged(String s, int v, Bundle bundle0) {
        switch(v) {
            case 0: {
                DJILocationLog.nf("onStatusChanged: 当前GPS状态为服务区外状态");
                break;
            }
            case 1: {
                DJILocationLog.nf("onStatusChanged: 当前GPS状态为暂停服务状态");
                break;
            }
            case 2: {
                DJILocationLog.nd("onStatusChanged: 当前GPS状态为可见状态");
                break;
            }
            default: {
                DJILocationLog.nf(("onStatusChanged: other status = " + v));
            }
        }
        if(this.bUI() != null) {
            this.bUI().onStatusChanged(s, v, bundle0);
        }
    }
}

