package com.google.firebase.iid;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.internal.firebase_messaging.zza;
import com.google.android.gms.internal.firebase_messaging.zzf;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.ScheduledExecutorService;

public final class zzab {
    private static zzab zza;
    private final Context zzb;
    private final ScheduledExecutorService zzc;
    private zzac zzd;
    private int zze;

    private zzab(Context context0, ScheduledExecutorService scheduledExecutorService0) {
    }

    private final int zza() {
    }

    static Context zza(zzab zzab0) {
    }

    private final Task zza(zzan zzan0) {
    }

    public static zzab zza(Context context0) {
        zzab zzab0;
        Class class0 = zzab.class;
        synchronized(class0) {
            if(zzab.zza == null) {
                zzab.zza = new zzab(context0, zza.zza().zza(1, new NamedThreadFactory("MessengerIpcClient"), zzf.zzb));
            }
            zzab0 = zzab.zza;
        }
        return zzab0;
    }

    public final Task zza(int v, Bundle bundle0) {
    }

    public final Task zzb(int v, Bundle bundle0) {
    }
}

