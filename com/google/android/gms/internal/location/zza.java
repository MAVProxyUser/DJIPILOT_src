package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public class zza implements IInterface {
    private final IBinder zza;
    private final String zzb;

    protected zza(IBinder iBinder0, String s) {
    }

    @Override  // android.os.IInterface
    public IBinder asBinder() {
        return this.zza;
    }

    protected final Parcel obtainAndWriteInterfaceToken() {
    }

    protected final Parcel transactAndReadException(int v, Parcel parcel0) throws RemoteException {
    }

    protected final void transactAndReadExceptionReturnVoid(int v, Parcel parcel0) throws RemoteException {
    }

    protected final void transactOneway(int v, Parcel parcel0) throws RemoteException {
        try {
            this.zza.transact(v, parcel0, null, 1);
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
        parcel0.recycle();
    }
}

