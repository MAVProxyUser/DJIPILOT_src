package com.mapzen.android.lost.internal;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;

public class FusionEngine extends LocationEngine implements LocationListener {
    private static final String TAG;
    public static final long irF;
    public static final long irG;
    private Location irH;
    private Location irI;
    static Clock irJ;
    private final LocationManager locationManager;

    static {
    }

    public FusionEngine(Context context0, Callback locationEngine$Callback0) {
    }

    private void Ccccc(long v) throws SecurityException {
    }

    private void Cccccc(long v) throws SecurityException {
    }

    private void Ccccccc(long v) throws SecurityException {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location location0, Location location1) {
    }

    private void cCn() {
    }

    private void cCo() {
    }

    private void cCp() {
    }

    @Override  // com.mapzen.android.lost.internal.LocationEngine
    protected void disable() throws SecurityException {
    }

    @Override  // com.mapzen.android.lost.internal.LocationEngine
    protected void enable() {
    }

    @Override  // com.mapzen.android.lost.internal.LocationEngine
    public Location getLastLocation() {
    }

    @Override  // com.mapzen.android.lost.internal.LocationEngine
    public boolean isProviderEnabled(String s) {
    }

    @Override  // android.location.LocationListener
    public void onLocationChanged(Location location0) {
    }

    @Override  // android.location.LocationListener
    public void onProviderDisabled(String s) {
    }

    @Override  // android.location.LocationListener
    public void onProviderEnabled(String s) {
        Callback locationEngine$Callback0 = this.cCs();
        if(locationEngine$Callback0 != null) {
            locationEngine$Callback0.st(s);
        }
    }

    @Override  // android.location.LocationListener
    public void onStatusChanged(String s, int v, Bundle bundle0) {
    }

    private void su(String s) {
        Location location0 = this.locationManager.getLastKnownLocation(s);
        if(location0 != null) {
            this.onLocationChanged(location0);
        }
    }
}

