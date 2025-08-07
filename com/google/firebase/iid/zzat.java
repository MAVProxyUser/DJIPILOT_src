package com.google.firebase.iid;

import android.util.Log;
import android.util.Pair;
import androidx.collection.ArrayMap;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Executor;

final class zzat {
    private final Executor zza;
    private final Map zzb;

    zzat(Executor executor0) {
        this.zzb = new ArrayMap();
        this.zza = executor0;
    }

    final Task zza(Pair pair0, Task task0) throws Exception {
    }

    final Task zza(String s, String s1, zzav zzav0) {
        Task task2;
        Task task0;
        Pair pair0;
        synchronized(this) {
            pair0 = new Pair(s, s1);
            task0 = (Task)this.zzb.get(pair0);
            if(task0 != null) {
                if(Log.isLoggable("FirebaseInstanceId", 3)) {
                    Log.d("FirebaseInstanceId", "Joining ongoing request for: " + pair0);
                }
                return task0;
            }
            goto label_8;
        }
        return task0;
        try {
        label_8:
            if(Log.isLoggable("FirebaseInstanceId", 3)) {
                Log.d("FirebaseInstanceId", "Making new request for: " + pair0);
            }
            Task task1 = zzav0.zza();
            zzas zzas0 = new zzas(this, pair0);
            task2 = task1.continueWithTask(this.zza, zzas0);
            this.zzb.put(pair0, task2);
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return task2;
    }
}

