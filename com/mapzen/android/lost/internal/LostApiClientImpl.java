package com.mapzen.android.lost.internal;

import android.content.Context;
import com.mapzen.android.lost.api.LocationServices;
import com.mapzen.android.lost.api.LostApiClient.ConnectionCallbacks;
import com.mapzen.android.lost.api.LostApiClient;

public class LostApiClientImpl implements LostApiClient {
    private final Context context;
    private final ClientManager irl;
    private ConnectionCallbacks isn;

    public LostApiClientImpl(Context context0, ConnectionCallbacks lostApiClient$ConnectionCallbacks0, ClientManager clientManager0) {
    }

    @Override  // com.mapzen.android.lost.api.LostApiClient
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectionCallbacks lostApiClient$ConnectionCallbacks0) {
        this.cCC().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.isn);
        this.isn = null;
    }

    private GeofencingApiImpl cCA() {
    }

    private SettingsApiImpl cCB() {
    }

    private FusedLocationProviderApiImpl cCC() {
        return (FusedLocationProviderApiImpl)LocationServices.iqO;
    }

    @Override  // com.mapzen.android.lost.api.LostApiClient
    public void connect() {
    }

    @Override  // com.mapzen.android.lost.api.LostApiClient
    public void disconnect() {
        this.cCC().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.isn);
        this.irl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        if(this.irl.cBW() > 0) {
            return;
        }
        this.cCB().disconnect();
        this.cCA().disconnect();
        this.cCC().disconnect();
    }

    @Override  // com.mapzen.android.lost.api.LostApiClient
    public boolean isConnected() {
        return (this.cCA().isConnected()) && (this.cCB().isConnected()) && (this.cCC().isConnected()) && (this.irl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this));
    }
}

