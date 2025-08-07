package com.google.android.gms.internal.ads_identifier;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzg extends zza implements zze {
    zzg(IBinder iBinder0) {
    }

    @Override  // com.google.android.gms.internal.ads_identifier.zze
    public final String getId() throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.ads_identifier.zze
    public final boolean zzb(boolean z) throws RemoteException {
        Parcel parcel0 = this.obtainAndWriteInterfaceToken();
        zzc.zza(parcel0, true);
        Parcel parcel1 = this.transactAndReadException(2, parcel0);
        boolean z1 = zzc.zza(parcel1);
        parcel1.recycle();
        return z1;
    }

    @Override  // com.google.android.gms.internal.ads_identifier.zze
    public final boolean zzc() throws RemoteException {
    }
}

