package com.google.android.gms.internal.base;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public class zaa implements IInterface {
    private final IBinder zaa;
    private final String zab;

    protected zaa(IBinder iBinder0, String s) {
    }

    @Override  // android.os.IInterface
    public IBinder asBinder() {
    }

    protected final Parcel zaa() {
        Parcel parcel0 = Parcel.obtain();
        parcel0.writeInterfaceToken(this.zab);
        return parcel0;
    }

    protected final Parcel zaa(int v, Parcel parcel0) throws RemoteException {
    }

    protected final void zab(int v, Parcel parcel0) throws RemoteException {
    }

    protected final void zac(int v, Parcel parcel0) throws RemoteException {
    }
}

