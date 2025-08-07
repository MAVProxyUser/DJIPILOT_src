package com.dji.mapkit.lbs.provider;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.IntentSender.SendIntentException;
import android.location.Location;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks;
import com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsResult;

class GooglePlayServicesLocationSource implements ConnectionCallbacks, OnConnectionFailedListener, ResultCallback, LocationListener {
    interface SourceListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationSettingsResult arg1);

        void onConnected(Bundle arg1);

        void onConnectionFailed(ConnectionResult arg1);

        void onConnectionSuspended(int arg1);

        void onLocationChanged(Location arg1);
    }

    private final LocationRequest gXx;
    private final SourceListener gYA;
    private final GoogleApiClient gYz;

    GooglePlayServicesLocationSource(Context context0, LocationRequest locationRequest0, SourceListener googlePlayServicesLocationSource$SourceListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Status status0, Activity activity0) throws IntentSender.SendIntentException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationSettingsResult locationSettingsResult0) {
    }

    boolean bUB() {
        return this.gYz.isConnected();
    }

    void bUC() {
    }

    void bUD() {
    }

    void bUE() {
    }

    void bUF() {
    }

    void bUG() {
        LocationServices.FusedLocationApi.removeLocationUpdates(this.gYz, this);
    }

    boolean bUH() {
        LocationAvailability locationAvailability0 = LocationServices.FusedLocationApi.getLocationAvailability(this.gYz);
        return locationAvailability0 != null && (locationAvailability0.isLocationAvailable());
    }

    Location getLastLocation() {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks
    public void onConnected(Bundle bundle0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient$OnConnectionFailedListener
    public void onConnectionFailed(ConnectionResult connectionResult0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks
    public void onConnectionSuspended(int v) {
    }

    @Override  // com.google.android.gms.location.LocationListener
    public void onLocationChanged(Location location0) {
    }

    @Override  // com.google.android.gms.common.api.ResultCallback
    public void onResult(Result result0) {
    }

    void requestLocationUpdate() {
    }
}

