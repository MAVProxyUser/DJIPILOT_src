package com.google.android.gms.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.location.zzb;

public abstract class zzv extends zzb implements zzu {
    @Override  // com.google.android.gms.internal.location.zzb
    public final boolean dispatchTransaction(int v, Parcel parcel0, Parcel parcel1, int v1) throws RemoteException {
    }

    public static zzu zzb(IBinder iBinder0) {
        if(iBinder0 == null) {
            return null;
        }
        IInterface iInterface0 = iBinder0.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        return (iInterface0 instanceof zzu) ? ((zzu)iInterface0) : new zzw(iBinder0);
    }
}

