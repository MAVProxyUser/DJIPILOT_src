package com.google.android.gms.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.tasks.TaskCompletionSource;

final class zzm extends TaskApiCall {
    zzm(FusedLocationProviderClient fusedLocationProviderClient0) {
    }

    @Override  // com.google.android.gms.common.api.internal.TaskApiCall
    public final void doExecute(AnyClient api$AnyClient0, TaskCompletionSource taskCompletionSource0) throws RemoteException {
        taskCompletionSource0.setResult(((zzaz)api$AnyClient0).zza());
    }
}

