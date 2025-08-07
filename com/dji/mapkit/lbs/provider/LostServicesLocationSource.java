package com.dji.mapkit.lbs.provider;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.IntentSender.SendIntentException;
import android.location.Location;
import com.mapzen.android.lost.api.LocationListener;
import com.mapzen.android.lost.api.LocationRequest;
import com.mapzen.android.lost.api.LocationServices;
import com.mapzen.android.lost.api.LocationSettingsResult;
import com.mapzen.android.lost.api.LostApiClient.ConnectionCallbacks;
import com.mapzen.android.lost.api.LostApiClient;
import com.mapzen.android.lost.api.Result;
import com.mapzen.android.lost.api.ResultCallback;
import com.mapzen.android.lost.api.Status;

class LostServicesLocationSource implements LocationListener, ConnectionCallbacks, ResultCallback {
    interface SourceListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationSettingsResult arg1);

        void onConnected();

        void onConnectionSuspended();

        void onLocationChanged(Location arg1);
    }

    private final LocationRequest gXI;
    private final LostApiClient gYE;
    private final SourceListener gYF;

    LostServicesLocationSource(Context context0, LocationRequest locationRequest0, SourceListener lostServicesLocationSource$SourceListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationSettingsResult locationSettingsResult0) {
    }

    @Override  // com.mapzen.android.lost.api.ResultCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Result result0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Status status0, Activity activity0) throws IntentSender.SendIntentException {
        status0.startResolutionForResult(activity0, 2);
    }

    void bUF() {
    }

    void bUG() {
    }

    boolean bUH() {
    }

    boolean bUM() {
    }

    void bUN() {
    }

    void bUO() {
    }

    void bUP() {
    }

    Location getLastLocation() {
        if(!this.gYE.isConnected()) {
            this.bUN();
            return null;
        }
        return LocationServices.iqO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gYE);
    }

    @Override  // com.mapzen.android.lost.api.LostApiClient$ConnectionCallbacks
    public void onConnected() {
    }

    @Override  // com.mapzen.android.lost.api.LostApiClient$ConnectionCallbacks
    public void onConnectionSuspended() {
    }

    @Override  // com.mapzen.android.lost.api.LocationListener
    public void onLocationChanged(Location location0) {
    }

    void requestLocationUpdate() {
    }
}

