package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.util.Log;
import com.google.android.gms.common.api.internal.BaseImplementation.ResultHolder;
import com.google.android.gms.location.LocationStatusCodes;

final class zzbb extends zzan {
    private ResultHolder zzdf;

    public zzbb(ResultHolder baseImplementation$ResultHolder0) {
    }

    @Override  // com.google.android.gms.internal.location.zzam
    public final void zza(int v, PendingIntent pendingIntent0) {
    }

    @Override  // com.google.android.gms.internal.location.zzam
    public final void zza(int v, String[] arr_s) {
    }

    @Override  // com.google.android.gms.internal.location.zzam
    public final void zzb(int v, String[] arr_s) {
    }

    private final void zze(int v) {
        if(this.zzdf == null) {
            Log.wtf("LocationClientImpl", "onRemoveGeofencesResult called multiple times");
            return;
        }
        this.zzdf.setResult(LocationStatusCodes.zzd(LocationStatusCodes.zzc(v)));
        this.zzdf = null;
    }
}

