package com.google.firebase.iid;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

final class zzk implements Continuation {
    private final FirebaseInstanceId zza;
    private final String zzb;
    private final String zzc;

    zzk(FirebaseInstanceId firebaseInstanceId0, String s, String s1) {
        this.zza = firebaseInstanceId0;
        this.zzb = s;
        this.zzc = s1;
    }

    @Override  // com.google.android.gms.tasks.Continuation
    public final Object then(Task task0) {
    }
}

