package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;

final class zzg extends zzj {
    private final PendingIntent zzbx;

    zzg(zze zze0, GoogleApiClient googleApiClient0, PendingIntent pendingIntent0) {
    }

    @Override  // com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl
    public final void doExecute(AnyClient api$AnyClient0) throws RemoteException {
        ((zzaz)api$AnyClient0).zzb(this.zzbx);
        this.setResult(Status.RESULT_SUCCESS);
    }
}

