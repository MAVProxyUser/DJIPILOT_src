package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.ExecutorService;

public final class zza implements zzb {
    private static final Object zza;
    private static zzbh zzb;
    private final Context zzc;
    private final ExecutorService zzd;

    static {
    }

    public zza(Context context0, ExecutorService executorService0) {
    }

    static final Task zza(Context context0, Intent intent0, Task task0) throws Exception {
    }

    private static zzbh zza(Context context0, String s) {
        Object object0 = zza.zza;
        synchronized(object0) {
            if(zza.zzb == null) {
                zza.zzb = new zzbh(context0, s);
            }
            return zza.zzb;
        }
    }

    static final Integer zza(Context context0, Intent intent0) throws Exception {
    }

    static final Integer zza(Task task0) throws Exception {
        return (int)-1;
    }

    @Override  // com.google.firebase.iid.zzb
    public final Task zza(Intent intent0) {
    }

    private static Task zzb(Context context0, Intent intent0) {
    }

    static final Integer zzb(Task task0) throws Exception {
    }
}

