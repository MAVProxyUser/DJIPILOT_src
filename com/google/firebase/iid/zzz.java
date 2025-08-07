package com.google.firebase.iid;

import android.content.Intent;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutorService;

final class zzz implements zzb {
    private final ExecutorService zza;

    zzz(ExecutorService executorService0) {
    }

    @Override  // com.google.firebase.iid.zzb
    public final Task zza(Intent intent0) {
        zzy zzy0 = new zzy(intent0);
        return Tasks.call(this.zza, zzy0);
    }
}

