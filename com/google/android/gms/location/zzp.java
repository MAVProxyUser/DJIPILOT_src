package com.google.android.gms.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.internal.location.zzad;
import com.google.android.gms.internal.location.zzak;
import com.google.android.gms.tasks.TaskCompletionSource;

final class zzp extends zzak {
    private final TaskCompletionSource zzab;

    zzp(FusedLocationProviderClient fusedLocationProviderClient0, TaskCompletionSource taskCompletionSource0) {
    }

    @Override  // com.google.android.gms.internal.location.zzaj
    public final void zza(zzad zzad0) throws RemoteException {
        Status status0 = zzad0.getStatus();
        if(status0 == null) {
            ApiException apiException0 = new ApiException(new Status(8, "Got null status from location service"));
            this.zzab.trySetException(apiException0);
            return;
        }
        if(status0.getStatusCode() == 0) {
            this.zzab.setResult(Boolean.valueOf(true));
            return;
        }
        ApiException apiException1 = ApiExceptionUtil.fromStatus(status0);
        this.zzab.trySetException(apiException1);
    }
}

