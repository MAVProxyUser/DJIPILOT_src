package com.mapbox.mapboxsdk.location.engine;

import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import android.os.Looper;

class MapboxFusedLocationEngineImpl extends AndroidLocationEngineImpl {
    static final class MapboxLocationEngineCallbackTransport implements LocationListener {
        private Location currentBestLocation;
        private final LocationEngineCallback ifK;

        MapboxLocationEngineCallbackTransport(LocationEngineCallback locationEngineCallback0) {
        }

        @Override  // android.location.LocationListener
        public void onLocationChanged(Location location0) {
        }

        @Override  // android.location.LocationListener
        public void onProviderDisabled(String s) {
        }

        @Override  // android.location.LocationListener
        public void onProviderEnabled(String s) {
        }

        @Override  // android.location.LocationListener
        public void onStatusChanged(String s, int v, Bundle bundle0) {
        }
    }

    private static final String TAG;

    MapboxFusedLocationEngineImpl(Context context0) {
    }

    private boolean Bu(int v) {
        switch(v) {
            case 0: 
            case 1: {
                return this.ifJ.equals("gps");
            }
            default: {
                return false;
            }
        }
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.AndroidLocationEngineImpl
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineCallback locationEngineCallback0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.AndroidLocationEngineImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineCallback locationEngineCallback0) throws SecurityException {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.AndroidLocationEngineImpl
    public LocationListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineCallback locationEngineCallback0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.AndroidLocationEngineImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineRequest locationEngineRequest0, PendingIntent pendingIntent0) throws SecurityException {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.AndroidLocationEngineImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineRequest locationEngineRequest0, LocationListener locationListener0, Looper looper0) throws SecurityException {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.AndroidLocationEngineImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineRequest locationEngineRequest0, Object object0, Looper looper0) throws SecurityException {
    }

    private Location ctk() {
    }
}

