package com.mapbox.mapboxsdk.location.engine;

import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;

class GoogleLocationEngineImpl implements LocationEngineImpl {
    static final class GoogleLastLocationEngineCallbackTransport implements OnFailureListener, OnSuccessListener {
        private final LocationEngineCallback ifK;

        GoogleLastLocationEngineCallbackTransport(LocationEngineCallback locationEngineCallback0) {
        }

        public void Wwwwwwwwwwwwwwwwwww(Location location0) {
        }

        @Override  // com.google.android.gms.tasks.OnFailureListener
        public void onFailure(Exception exception0) {
        }

        @Override  // com.google.android.gms.tasks.OnSuccessListener
        public void onSuccess(Object object0) {
        }
    }

    static final class GoogleLocationEngineCallbackTransport extends LocationCallback {
        private final LocationEngineCallback ifK;

        GoogleLocationEngineCallbackTransport(LocationEngineCallback locationEngineCallback0) {
        }

        @Override  // com.google.android.gms.location.LocationCallback
        public void onLocationResult(LocationResult locationResult0) {
        }
    }

    private final FusedLocationProviderClient ifL;

    GoogleLocationEngineImpl(Context context0) {
    }

    GoogleLocationEngineImpl(FusedLocationProviderClient fusedLocationProviderClient0) {
    }

    private static int Bs(int v) {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngineImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(PendingIntent pendingIntent0) {
        if(pendingIntent0 != null) {
            this.ifL.removeLocationUpdates(pendingIntent0);
        }
    }

    public LocationCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineCallback locationEngineCallback0) {
    }

    private static LocationRequest Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineRequest locationEngineRequest0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngineImpl
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineCallback locationEngineCallback0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngineImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineCallback locationEngineCallback0) throws SecurityException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCallback locationCallback0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngineImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineRequest locationEngineRequest0, PendingIntent pendingIntent0) throws SecurityException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineRequest locationEngineRequest0, LocationCallback locationCallback0, Looper looper0) throws SecurityException {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngineImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineRequest locationEngineRequest0, Object object0, Looper looper0) throws SecurityException {
    }

    @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngineImpl
    public void em(Object object0) {
    }
}

