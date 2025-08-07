package com.google.android.gms.internal.location;

import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;

final class zzr extends zzab {
    private final LocationRequest zzck;
    private final LocationListener zzcl;

    zzr(zzq zzq0, GoogleApiClient googleApiClient0, LocationRequest locationRequest0, LocationListener locationListener0) {
    }

    @Override  // com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl
    public final void doExecute(AnyClient api$AnyClient0) throws RemoteException {
        zzac zzac0 = new zzac(this);
        Looper looper0 = zzbm.zzc();
        ((zzaz)api$AnyClient0).zza(this.zzck, ListenerHolders.createListenerHolder(this.zzcl, looper0, LocationListener.class.getSimpleName()), zzac0);
    }
}

