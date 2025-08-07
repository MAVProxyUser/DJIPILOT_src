package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.ActivityTransitionRequest;

final class zzh extends zzj {
    private final ActivityTransitionRequest zzby;
    private final PendingIntent zzbz;

    zzh(zze zze0, GoogleApiClient googleApiClient0, ActivityTransitionRequest activityTransitionRequest0, PendingIntent pendingIntent0) {
        this.zzby = activityTransitionRequest0;
        this.zzbz = pendingIntent0;
        super(googleApiClient0);
    }

    @Override  // com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl
    public final void doExecute(AnyClient api$AnyClient0) throws RemoteException {
    }
}

