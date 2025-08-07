package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.RemoteException;

public abstract class zzan extends zzb implements zzam {
    @Override  // com.google.android.gms.internal.location.zzb
    protected final boolean dispatchTransaction(int v, Parcel parcel0, Parcel parcel1, int v1) throws RemoteException {
        switch(v) {
            case 1: {
                this.zza(parcel0.readInt(), parcel0.createStringArray());
                return true;
            }
            case 2: {
                this.zzb(parcel0.readInt(), parcel0.createStringArray());
                return true;
            }
            case 3: {
                this.zza(parcel0.readInt(), ((PendingIntent)zzc.zza(parcel0, PendingIntent.CREATOR)));
                return true;
            }
            default: {
                return false;
            }
        }
    }
}

