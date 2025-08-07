package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.RemoteException;

public abstract class zzak extends zzb implements zzaj {
    @Override  // com.google.android.gms.internal.location.zzb
    protected final boolean dispatchTransaction(int v, Parcel parcel0, Parcel parcel1, int v1) throws RemoteException {
        if(v == 1) {
            this.zza(((zzad)zzc.zza(parcel0, zzad.CREATOR)));
            return true;
        }
        return false;
    }
}

