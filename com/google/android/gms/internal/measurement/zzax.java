package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.measurement.internal.zzhp;

final class zzax extends zza {
    private final zzhp zzc;
    private final zzx zzd;

    zzax(zzx zzx0, zzhp zzhp0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzx$zza
    final void zza() throws RemoteException {
        Pair pair0;
        int v = 0;
        while(v < zzx.zzd(this.zzd).size()) {
            Object object0 = ((Pair)zzx.zzd(this.zzd).get(v)).first;
            if(this.zzc.equals(object0)) {
                pair0 = (Pair)zzx.zzd(this.zzd).get(v);
                goto label_9;
            }
            ++v;
        }
        pair0 = null;
    label_9:
        if(pair0 == null) {
            Log.w(zzx.zzb(this.zzd), "OnEventListener had not been registered.");
            return;
        }
        this.zzd.zzr.unregisterOnMeasurementEventListener(((zzs)pair0.second));
        zzx.zzd(this.zzd).remove(pair0);
    }
}

