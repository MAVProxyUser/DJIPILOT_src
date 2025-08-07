package com.mapzen.android.lost.internal;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.location.Location;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.mapzen.android.lost.api.FusedLocationProviderApi;
import com.mapzen.android.lost.api.LocationAvailability;
import com.mapzen.android.lost.api.LocationCallback;
import com.mapzen.android.lost.api.LocationListener;
import com.mapzen.android.lost.api.LocationRequest;
import com.mapzen.android.lost.api.LostApiClient.ConnectionCallbacks;
import com.mapzen.android.lost.api.LostApiClient;
import com.mapzen.android.lost.api.PendingResult;
import java.util.List;
import java.util.Map;

public class FusedLocationProviderApiImpl extends ApiImpl implements ServiceConnection, FusedLocationProviderApi, EventCallbacks {
    private static final String TAG;
    private Context context;
    private FusedLocationServiceConnectionManager iri;
    private FusedLocationServiceCallbackManager irj;
    private RequestManager irk;
    private ClientManager irl;
    private boolean irm;
    IFusedLocationProviderService irn;
    Stub iro;

    static {
    }

    public FusedLocationProviderApiImpl(FusedLocationServiceConnectionManager fusedLocationServiceConnectionManager0, FusedLocationServiceCallbackManager fusedLocationServiceCallbackManager0, RequestManager requestManager0, ClientManager clientManager0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectionCallbacks lostApiClient$ConnectionCallbacks0) {
    }

    static FusedLocationServiceCallbackManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FusedLocationProviderApiImpl fusedLocationProviderApiImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationRequest locationRequest0) {
    }

    @Override  // com.mapzen.android.lost.internal.FusedLocationServiceConnectionManager$EventCallbacks
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IBinder iBinder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectionCallbacks lostApiClient$ConnectionCallbacks0) {
    }

    static ClientManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FusedLocationProviderApiImpl fusedLocationProviderApiImpl0) {
        return fusedLocationProviderApiImpl0.irl;
    }

    @Override  // com.mapzen.android.lost.api.FusedLocationProviderApi
    public LocationAvailability Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FusedLocationProviderApiImpl fusedLocationProviderApiImpl0) {
        return fusedLocationProviderApiImpl0.context;
    }

    @Override  // com.mapzen.android.lost.api.FusedLocationProviderApi
    public Location Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lostApiClient0);
        try {
            return this.irn.getLastLocation();
        }
        catch(RemoteException remoteException0) {
            try {
                Log.e(FusedLocationProviderApiImpl.TAG, "Error occurred trying to get last Location", remoteException0);
            }
            catch(Throwable unused_ex) {
            }
            return null;
        }
        catch(Throwable unused_ex) {
            return null;
        }
    }

    @Override  // com.mapzen.android.lost.api.FusedLocationProviderApi
    public PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, PendingIntent pendingIntent0) {
    }

    @Override  // com.mapzen.android.lost.api.FusedLocationProviderApi
    public PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, Location location0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lostApiClient0);
        try {
            this.irn.Wwwwwwwwwwwwwww(location0);
            return new SimplePendingResult(true);
        }
        catch(RemoteException remoteException0) {
            Log.e("FusedLocationProviderApiImpl", "Error occurred trying to set mock location", remoteException0);
            return new SimplePendingResult(true);
        }
    }

    @Override  // com.mapzen.android.lost.api.FusedLocationProviderApi
    public PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationCallback locationCallback0) {
    }

    @Override  // com.mapzen.android.lost.api.FusedLocationProviderApi
    public PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationListener locationListener0) {
    }

    @Override  // com.mapzen.android.lost.api.FusedLocationProviderApi
    public PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationRequest locationRequest0, PendingIntent pendingIntent0) {
    }

    @Override  // com.mapzen.android.lost.api.FusedLocationProviderApi
    public PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationRequest locationRequest0, LocationCallback locationCallback0, Looper looper0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lostApiClient0);
        this.irk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lostApiClient0, locationRequest0, locationCallback0);
        this.irl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lostApiClient0, locationRequest0, locationCallback0, looper0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationRequest0);
        return new SimplePendingResult(true);
    }

    @Override  // com.mapzen.android.lost.api.FusedLocationProviderApi
    public PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationRequest locationRequest0, LocationListener locationListener0) {
    }

    @Override  // com.mapzen.android.lost.api.FusedLocationProviderApi
    public PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationRequest locationRequest0, LocationListener locationListener0, Looper looper0) {
    }

    @Override  // com.mapzen.android.lost.api.FusedLocationProviderApi
    public PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, String s, String s1) {
    }

    @Override  // com.mapzen.android.lost.api.FusedLocationProviderApi
    public PendingResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ConnectionCallbacks lostApiClient$ConnectionCallbacks0) {
        this.iri.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, lostApiClient$ConnectionCallbacks0);
    }

    public Map cBY() {
    }

    private void cCc() {
    }

    FusedLocationServiceConnectionManager cCd() {
    }

    void cCe() {
    }

    void cCf() {
    }

    @Override  // com.mapzen.android.lost.internal.FusedLocationServiceConnectionManager$EventCallbacks
    public void ca(Context context0) {
    }

    public void disconnect() {
    }

    private void ea(List list0) {
    }

    public boolean isConnected() {
        return this.iri.isConnected();
    }

    public boolean isConnecting() {
    }

    @Override  // com.mapzen.android.lost.internal.FusedLocationServiceConnectionManager$EventCallbacks
    public void onDisconnect() {
    }

    @Override  // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
    }

    @Override  // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName0) {
    }

    class com.mapzen.android.lost.internal.FusedLocationProviderApiImpl.1 extends Stub {
        final FusedLocationProviderApiImpl irp;

        com.mapzen.android.lost.internal.FusedLocationProviderApiImpl.1(FusedLocationProviderApiImpl fusedLocationProviderApiImpl0) {
        }

        @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationAvailability locationAvailability0) throws RemoteException {
        }

        @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderCallback
        public long cCg() throws RemoteException {
        }

        @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderCallback
        public void onLocationChanged(Location location0) throws RemoteException {

            class com.mapzen.android.lost.internal.FusedLocationProviderApiImpl.1.1 implements Runnable {
                final Location dTC;
                final com.mapzen.android.lost.internal.FusedLocationProviderApiImpl.1 irq;

                com.mapzen.android.lost.internal.FusedLocationProviderApiImpl.1.1(com.mapzen.android.lost.internal.FusedLocationProviderApiImpl.1 fusedLocationProviderApiImpl$10, Location location0) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

}

