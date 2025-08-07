package com.mapzen.android.lost.internal;

import android.location.Location;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.mapzen.android.lost.api.LocationAvailability;

public interface IFusedLocationProviderCallback extends IInterface {
    public static abstract class Stub extends Binder implements IFusedLocationProviderCallback {
        static class Proxy implements IFusedLocationProviderCallback {
            private IBinder mRemote;

            Proxy(IBinder iBinder0) {
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationAvailability locationAvailability0) throws RemoteException {
            }

            @Override  // android.os.IInterface
            public IBinder asBinder() {
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderCallback
            public long cCg() throws RemoteException {
            }

            public String getInterfaceDescriptor() {
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderCallback
            public void onLocationChanged(Location location0) throws RemoteException {
            }
        }

        private static final String DESCRIPTOR;
        static final int irT;
        static final int irU;
        static final int irV;

        public static IFusedLocationProviderCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IBinder iBinder0) {
        }

        @Override  // android.os.IInterface
        public IBinder asBinder() {
        }

        @Override  // android.os.Binder
        public boolean onTransact(int v, Parcel parcel0, Parcel parcel1, int v1) throws RemoteException {
            if(v != 1) {
                Location location0 = null;
                switch(v) {
                    case 2: {
                        parcel0.enforceInterface("com.mapzen.android.lost.internal.IFusedLocationProviderCallback");
                        if(parcel0.readInt() != 0) {
                            location0 = (Location)Location.CREATOR.createFromParcel(parcel0);
                        }
                        this.onLocationChanged(location0);
                        parcel1.writeNoException();
                        return true;
                    }
                    case 3: {
                        parcel0.enforceInterface("com.mapzen.android.lost.internal.IFusedLocationProviderCallback");
                        if(parcel0.readInt() != 0) {
                            location0 = (LocationAvailability)LocationAvailability.CREATOR.createFromParcel(parcel0);
                        }
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LocationAvailability)location0));
                        parcel1.writeNoException();
                        return true;
                    }
                    case 0x5F4E5446: {
                        break;
                    }
                    default: {
                        return super.onTransact(v, parcel0, parcel1, v1);
                    }
                }
                parcel1.writeString("com.mapzen.android.lost.internal.IFusedLocationProviderCallback");
                return true;
            }
            parcel0.enforceInterface("com.mapzen.android.lost.internal.IFusedLocationProviderCallback");
            long v2 = this.cCg();
            parcel1.writeNoException();
            parcel1.writeLong(v2);
            return true;
        }
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationAvailability arg1) throws RemoteException;

    long cCg() throws RemoteException;

    void onLocationChanged(Location arg1) throws RemoteException;
}

