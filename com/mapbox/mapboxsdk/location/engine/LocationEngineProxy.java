package com.mapbox.mapboxsdk.location.engine;

import android.app.PendingIntent;
import android.os.Looper;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

class LocationEngineProxy implements LocationEngine {
    private final LocationEngineImpl ifO;
    private Map ifP;

    LocationEngineProxy(LocationEngineImpl locationEngineImpl0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngine
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(PendingIntent pendingIntent0) {
        this.ifO.Wwwwwwwwwwwwwwwwwwwwwwwwwww(pendingIntent0);
    }

    Object Wwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineCallback locationEngineCallback0) {
    }

    Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineCallback locationEngineCallback0) {
        if(this.ifP == null) {
            this.ifP = new ConcurrentHashMap();
        }
        Object object0 = this.ifP.get(locationEngineCallback0);
        if(object0 == null) {
            object0 = this.ifO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationEngineCallback0);
        }
        this.ifP.put(locationEngineCallback0, object0);
        return object0;
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngine
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineCallback locationEngineCallback0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngine
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineCallback locationEngineCallback0) throws SecurityException {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngine
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineRequest locationEngineRequest0, PendingIntent pendingIntent0) throws SecurityException {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngine
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineRequest locationEngineRequest0, LocationEngineCallback locationEngineCallback0, Looper looper0) throws SecurityException {
        Utils.checkNotNull(locationEngineRequest0, "request == null");
        Utils.checkNotNull(locationEngineCallback0, "callback == null");
        LocationEngineImpl locationEngineImpl0 = this.ifO;
        Object object0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationEngineCallback0);
        if(looper0 == null) {
            looper0 = Looper.getMainLooper();
        }
        locationEngineImpl0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationEngineRequest0, object0, looper0);
    }

    int cth() {
    }
}

