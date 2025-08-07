package com.google.firebase.iid;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

abstract class zzan {
    final int zza;
    final TaskCompletionSource zzb;
    final int zzc;
    final Bundle zzd;

    zzan(int v, int v1, Bundle bundle0) {
    }

    @Override
    public String toString() {
        boolean z = this.zza();
        return "Request { what=" + this.zzc + " id=" + this.zza + " oneWay=" + z + "}";
    }

    abstract void zza(Bundle arg1);

    final void zza(zzam zzam0) {
    }

    final void zza(Object object0) {
        if(Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Finishing " + this + " with " + object0);
        }
        this.zzb.setResult(object0);
    }

    abstract boolean zza();
}

