package com.google.firebase.iid;

import android.util.Pair;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

final class zzas implements Continuation {
    private final zzat zza;
    private final Pair zzb;

    zzas(zzat zzat0, Pair pair0) {
        this.zza = zzat0;
        this.zzb = pair0;
    }

    @Override  // com.google.android.gms.tasks.Continuation
    public final Object then(Task task0) {
        return this.zza.zza(this.zzb, task0);
    }
}

