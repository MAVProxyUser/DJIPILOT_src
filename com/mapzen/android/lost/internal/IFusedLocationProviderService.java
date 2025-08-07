package com.mapzen.android.lost.internal;

import android.location.Location;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.mapzen.android.lost.api.LocationAvailability;
import com.mapzen.android.lost.api.LocationRequest;
import java.util.List;

public interface IFusedLocationProviderService extends IInterface {
    public static abstract class Stub extends Binder implements IFusedLocationProviderService {
        static class Proxy implements IFusedLocationProviderService {
            private IBinder mRemote;

            Proxy(IBinder iBinder0) {
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderService
            public void Wwwwwwwwwwwwwww(Location location0) throws RemoteException {
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderService
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationRequest locationRequest0) throws RemoteException {
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderService
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IFusedLocationProviderCallback iFusedLocationProviderCallback0) throws RemoteException {
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderService
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IFusedLocationProviderCallback iFusedLocationProviderCallback0) throws RemoteException {
                Parcel parcel0 = Parcel.obtain();
                Parcel parcel1 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("com.mapzen.android.lost.internal.IFusedLocationProviderService");
                    parcel0.writeStrongBinder((iFusedLocationProviderCallback0 == null ? null : iFusedLocationProviderCallback0.asBinder()));
                    this.mRemote.transact(1, parcel0, parcel1, 0);
                    parcel1.readException();
                }
                catch(Throwable throwable0) {
                    parcel1.recycle();
                    parcel0.recycle();
                    throw throwable0;
                }
                parcel1.recycle();
                parcel0.recycle();
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderService
            public void Zzzzz(String s, String s1) throws RemoteException {
            }

            @Override  // android.os.IInterface
            public IBinder asBinder() {
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderService
            public LocationAvailability cCh() throws RemoteException {
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderService
            public void eb(List list0) throws RemoteException {
            }

            public String getInterfaceDescriptor() {
                return "com.mapzen.android.lost.internal.IFusedLocationProviderService";
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderService
            public Location getLastLocation() throws RemoteException {
                Location location0;
                Parcel parcel0 = Parcel.obtain();
                Parcel parcel1 = Parcel.obtain();
                try {
                    parcel0.writeInterfaceToken("com.mapzen.android.lost.internal.IFusedLocationProviderService");
                    this.mRemote.transact(3, parcel0, parcel1, 0);
                    parcel1.readException();
                    if(parcel1.readInt() == 0) {
                        goto label_13;
                    }
                    else {
                        location0 = (Location)Location.CREATOR.createFromParcel(parcel1);
                    }
                    goto label_14;
                }
                catch(Throwable throwable0) {
                    parcel1.recycle();
                    parcel0.recycle();
                    throw throwable0;
                }
            label_13:
                location0 = null;
            label_14:
                parcel1.recycle();
                parcel0.recycle();
                return location0;
            }

            @Override  // com.mapzen.android.lost.internal.IFusedLocationProviderService
            public void oD(boolean z) throws RemoteException {
            }
        }

        private static final String DESCRIPTOR;
        static final int irW;
        static final int irX;
        static final int irY;
        static final int irZ;
        static final int isa;
        static final int isb;
        static final int isc;
        static final int isd;
        static final int ise;

        public static IFusedLocationProviderService Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IBinder iBinder0) {
        }

        @Override  // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override  // android.os.Binder
        public boolean onTransact(int v, Parcel parcel0, Parcel parcel1, int v1) throws RemoteException {
            if(v != 0x5F4E5446) {
                LocationRequest locationRequest0 = null;
                boolean z = false;
                switch(v) {
                    case 1: {
                        parcel0.enforceInterface("com.mapzen.android.lost.internal.IFusedLocationProviderService");
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(com.mapzen.android.lost.internal.IFusedLocationProviderCallback.Stub.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(parcel0.readStrongBinder()));
                        parcel1.writeNoException();
                        return true;
                    }
                    case 2: {
                        parcel0.enforceInterface("com.mapzen.android.lost.internal.IFusedLocationProviderService");
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(com.mapzen.android.lost.internal.IFusedLocationProviderCallback.Stub.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(parcel0.readStrongBinder()));
                        parcel1.writeNoException();
                        return true;
                    }
                    case 3: {
                        parcel0.enforceInterface("com.mapzen.android.lost.internal.IFusedLocationProviderService");
                        Location location0 = this.getLastLocation();
                        parcel1.writeNoException();
                        if(location0 != null) {
                            parcel1.writeInt(1);
                            location0.writeToParcel(parcel1, 1);
                            return true;
                        }
                        parcel1.writeInt(0);
                        return true;
                    }
                    case 4: {
                        parcel0.enforceInterface("com.mapzen.android.lost.internal.IFusedLocationProviderService");
                        LocationAvailability locationAvailability0 = this.cCh();
                        parcel1.writeNoException();
                        if(locationAvailability0 != null) {
                            parcel1.writeInt(1);
                            locationAvailability0.writeToParcel(parcel1, 1);
                            return true;
                        }
                        parcel1.writeInt(0);
                        return true;
                    }
                    case 5: {
                        parcel0.enforceInterface("com.mapzen.android.lost.internal.IFusedLocationProviderService");
                        if(parcel0.readInt() != 0) {
                            locationRequest0 = (LocationRequest)LocationRequest.CREATOR.createFromParcel(parcel0);
                        }
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationRequest0);
                        parcel1.writeNoException();
                        return true;
                    }
                    case 6: {
                        parcel0.enforceInterface("com.mapzen.android.lost.internal.IFusedLocationProviderService");
                        this.eb(parcel0.createTypedArrayList(LocationRequest.CREATOR));
                        parcel1.writeNoException();
                        return true;
                    }
                    case 7: {
                        parcel0.enforceInterface("com.mapzen.android.lost.internal.IFusedLocationProviderService");
                        if(parcel0.readInt() != 0) {
                            z = true;
                        }
                        this.oD(z);
                        parcel1.writeNoException();
                        return true;
                    }
                    case 8: {
                        parcel0.enforceInterface("com.mapzen.android.lost.internal.IFusedLocationProviderService");
                        if(parcel0.readInt() != 0) {
                            locationRequest0 = (Location)Location.CREATOR.createFromParcel(parcel0);
                        }
                        this.Wwwwwwwwwwwwwww(((Location)locationRequest0));
                        parcel1.writeNoException();
                        return true;
                    }
                    case 9: {
                        break;
                    }
                    default: {
                        return super.onTransact(v, parcel0, parcel1, v1);
                    }
                }
                parcel0.enforceInterface("com.mapzen.android.lost.internal.IFusedLocationProviderService");
                this.Zzzzz(parcel0.readString(), parcel0.readString());
                parcel1.writeNoException();
                return true;
            }
            parcel1.writeString("com.mapzen.android.lost.internal.IFusedLocationProviderService");
            return true;
        }
    }

    void Wwwwwwwwwwwwwww(Location arg1) throws RemoteException;

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationRequest arg1) throws RemoteException;

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IFusedLocationProviderCallback arg1) throws RemoteException;

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IFusedLocationProviderCallback arg1) throws RemoteException;

    void Zzzzz(String arg1, String arg2) throws RemoteException;

    LocationAvailability cCh() throws RemoteException;

    void eb(List arg1) throws RemoteException;

    Location getLastLocation() throws RemoteException;

    void oD(boolean arg1) throws RemoteException;
}

