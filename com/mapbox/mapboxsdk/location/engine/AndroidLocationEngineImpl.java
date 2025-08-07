package com.mapbox.mapboxsdk.location.engine;

import android.app.PendingIntent;
import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;

class AndroidLocationEngineImpl implements LocationEngineImpl {
    static final class AndroidLocationEngineCallbackTransport implements LocationListener {
        private final LocationEngineCallback ifK;

        AndroidLocationEngineCallbackTransport(LocationEngineCallback locationEngineCallback0) {
            this.ifK = locationEngineCallback0;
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
    String ifJ;
    final LocationManager locationManager;

    AndroidLocationEngineImpl(Context context0) {
    }

    private String Bo(int v) {
        if(v != 3) {
            Criteria criteria0 = AndroidLocationEngineImpl.Bp(v);
            String s = this.locationManager.getBestProvider(criteria0, true);
            return s == null ? "passive" : s;
        }
        return "passive";
    }

    static Criteria Bp(int v) {
    }

    private static int Bq(int v) {
    }

    private static int Br(int v) {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngineImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(PendingIntent pendingIntent0) {
        if(pendingIntent0 != null) {
            this.locationManager.removeUpdates(pendingIntent0);
        }
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngineImpl
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineCallback locationEngineCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationListener locationListener0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngineImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineCallback locationEngineCallback0) throws SecurityException {
        Location location0 = this.qi(this.ifJ);
        if(location0 != null) {
            locationEngineCallback0.onSuccess(LocationEngineResult.Wwwwwwwwwwwwwwwwww(location0));
            return;
        }
        for(Object object0: this.locationManager.getAllProviders()) {
            Location location1 = this.qi(((String)object0));
            if(location1 == null) {
                continue;
            }
            locationEngineCallback0.onSuccess(LocationEngineResult.Wwwwwwwwwwwwwwwwww(location1));
            return;
        }
        locationEngineCallback0.onFailure(new Exception("Last location unavailable"));
    }

    public LocationListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineCallback locationEngineCallback0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngineImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineRequest locationEngineRequest0, PendingIntent pendingIntent0) throws SecurityException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineRequest locationEngineRequest0, LocationListener locationListener0, Looper looper0) throws SecurityException {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngineImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineRequest locationEngineRequest0, Object object0, Looper looper0) throws SecurityException {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationEngineRequest0, ((LocationListener)object0), looper0);
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngineImpl
    public void em(Object object0) {
    }

    Location qi(String s) throws SecurityException {
        try {
            return this.locationManager.getLastKnownLocation(s);
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            Log.e("AndroidLocationEngine", illegalArgumentException0.toString());
            return null;
        }
    }
}

