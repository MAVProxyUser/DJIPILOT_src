package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.util.Log;
import com.google.android.gms.common.api.internal.BaseImplementation.ResultHolder;

final class zzba extends zzan {
    private ResultHolder zzdf;

    public zzba(ResultHolder baseImplementation$ResultHolder0) {
    }

    @Override  // com.google.android.gms.internal.location.zzam
    public final void zza(int v, PendingIntent pendingIntent0) {
        Log.wtf("LocationClientImpl", "Unexpected call to onRemoveGeofencesByPendingIntentResult");
    }

    @Override  // com.google.android.gms.internal.location.zzam
    public final void zza(int v, String[] arr_s) {
    }

    @Override  // com.google.android.gms.internal.location.zzam
    public final void zzb(int v, String[] arr_s) {
    }
}

