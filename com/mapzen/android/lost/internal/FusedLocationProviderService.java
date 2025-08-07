package com.mapzen.android.lost.internal;

import android.app.Service;
import android.content.Intent;
import android.location.Location;
import android.os.IBinder;
import android.os.RemoteException;
import com.mapzen.android.lost.api.LocationAvailability;
import com.mapzen.android.lost.api.LocationRequest;
import java.util.List;

public class FusedLocationProviderService extends Service {
    private FusedLocationProviderServiceDelegate irr;
    private final Stub irs;

    public FusedLocationProviderService() {
        this.irs = new Stub() {
            final FusedLocationProviderService irt;

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderService
            public void Wwwwwwwwwwwwwww(Location location0) throws RemoteException {
                FusedLocationProviderService.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.irt).Wwwwwwwwwwwwwww(location0);
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderService
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationRequest locationRequest0) throws RemoteException {
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderService
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IFusedLocationProviderCallback iFusedLocationProviderCallback0) throws RemoteException {
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderService
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IFusedLocationProviderCallback iFusedLocationProviderCallback0) throws RemoteException {
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderService
            public void Zzzzz(String s, String s1) throws RemoteException {
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderService
            public LocationAvailability cCh() throws RemoteException {
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderService
            public void eb(List list0) throws RemoteException {
                FusedLocationProviderService.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.irt).eb(list0);
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderService
            public Location getLastLocation() throws RemoteException {
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderService
            public void oD(boolean z) throws RemoteException {
                FusedLocationProviderService.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.irt).oD(z);
            }
        };
    }

    static FusedLocationProviderServiceDelegate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FusedLocationProviderService fusedLocationProviderService0) {
    }

    @Override  // android.app.Service
    public IBinder onBind(Intent intent0) {
        return this.irs;
    }

    @Override  // android.app.Service
    public void onCreate() {
    }
}

