package com.mapzen.android.lost.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import com.mapzen.android.lost.api.Geofence;
import com.mapzen.android.lost.api.GeofencingApi;
import com.mapzen.android.lost.api.GeofencingRequest;
import com.mapzen.android.lost.api.LostApiClient;
import com.mapzen.android.lost.api.PendingResult;
import java.util.HashMap;
import java.util.List;

public class GeofencingApiImpl extends ApiImpl implements GeofencingApi {
    private Context context;
    private final HashMap irL;
    private Intent irM;
    private IntentFactory irN;
    private IntentFactory irO;
    private IdGenerator irP;
    private HashMap irQ;
    private HashMap irR;
    private HashMap irS;
    private LocationManager locationManager;

    public GeofencingApiImpl(IntentFactory intentFactory0, IntentFactory intentFactory1, IdGenerator idGenerator0) {
    }

    public PendingIntent Cx(int v) {
    }

    public Geofence Cy(int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geofence geofence0) {
    }

    @Override  // com.mapzen.android.lost.api.GeofencingApi
    public PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, PendingIntent pendingIntent0) throws SecurityException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geofence geofence0) {
    }

    private PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, Geofence geofence0, PendingIntent pendingIntent0) throws SecurityException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, String s) throws SecurityException {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lostApiClient0, ((PendingIntent)this.irL.get(s)));
    }

    @Override  // com.mapzen.android.lost.api.GeofencingApi
    public PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, GeofencingRequest geofencingRequest0, PendingIntent pendingIntent0) throws SecurityException {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lostApiClient0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lostApiClient0, geofencingRequest0.getGeofences(), pendingIntent0);
        return new SimplePendingResult(true);
    }

    @Override  // com.mapzen.android.lost.api.GeofencingApi
    public PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, List list0) {
    }

    @Override  // com.mapzen.android.lost.api.GeofencingApi
    public PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, List list0, PendingIntent pendingIntent0) throws SecurityException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geofence geofence0, int v) {
    }

    public void connect(Context context0) {
    }

    public void disconnect() {
    }

    public boolean isConnected() {
    }
}

