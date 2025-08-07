package com.mapzen.android.lost.internal;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.mapzen.android.lost.api.LocationAvailability;
import com.mapzen.android.lost.api.LocationRequest;
import java.util.List;
import java.util.Map;

public class FusedLocationProviderServiceDelegate implements Callback {
    private static final String TAG;
    private Context context;
    private boolean iru;
    private LocationEngine irv;
    private Map irw;

    static {
    }

    public FusedLocationProviderServiceDelegate(Context context0) {
    }

    public void Wwwwwwwwwwwwwww(Location location0) {
    }

    @Override  // com.mapzen.android.lost.internal.LocationEngine$Callback
    public void Wwwwwwwwwwwwwwwwwwwwwwww(Location location0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationRequest locationRequest0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IFusedLocationProviderCallback iFusedLocationProviderCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IFusedLocationProviderCallback iFusedLocationProviderCallback0) {
    }

    public void Zzzzz(String s, String s1) {
    }

    public LocationAvailability cCh() {
    }

    private void cCi() {
    }

    private void cCj() {
        LocationAvailability locationAvailability0 = this.irv.cCu();
        for(Object object0: this.irw.values()) {
            IFusedLocationProviderCallback iFusedLocationProviderCallback0 = (IFusedLocationProviderCallback)object0;
            try {
                iFusedLocationProviderCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationAvailability0);
            }
            catch(RemoteException remoteException0) {
                Log.e(FusedLocationProviderServiceDelegate.TAG, "Error occurred trying to report a new LocationAvailability", remoteException0);
            }
        }
    }

    Map cCk() {
    }

    public void eb(List list0) {
    }

    public Location getLastLocation() {
    }

    public void oD(boolean z) {
    }

    @Override  // com.mapzen.android.lost.internal.LocationEngine$Callback
    public void ss(String s) {
    }

    @Override  // com.mapzen.android.lost.internal.LocationEngine$Callback
    public void st(String s) {
        this.cCj();
        ((LocationManager)this.context.getSystemService("location")).requestSingleUpdate(s, new LocationListener() {
            final FusedLocationProviderServiceDelegate irx;

            @Override  // android.location.LocationListener
            public void onLocationChanged(Location location0) {
                this.irx.cCj();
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
        }, Looper.myLooper());
    }
}

