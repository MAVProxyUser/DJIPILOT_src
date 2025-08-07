package com.google.android.gms.measurement.internal;

import android.app.ActivityManager.RunningAppProcessInfo;
import android.app.ActivityManager;
import android.os.Build.VERSION;
import com.google.android.gms.internal.measurement.zzle;

final class zzkm {
    final zzke zza;

    zzkm(zzke zzke0) {
    }

    final void zza() {
        if(zzle.zzb()) {
            zzfc zzfc0 = zzap.zzaz;
            if(this.zza.zzt().zza(zzfc0)) {
                this.zza.zzd();
                if(this.zza.zzs().zza(this.zza.zzm().currentTimeMillis())) {
                    this.zza.zzs().zzm.zza(true);
                    if(Build.VERSION.SDK_INT >= 16) {
                        ActivityManager.RunningAppProcessInfo activityManager$RunningAppProcessInfo0 = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(activityManager$RunningAppProcessInfo0);
                        if(activityManager$RunningAppProcessInfo0.importance == 100) {
                            this.zza.zzr().zzx().zza("Detected application was in foreground");
                            this.zzb(this.zza.zzm().currentTimeMillis(), false);
                        }
                    }
                }
            }
        }
    }

    final void zza(long v, boolean z) {
    }

    private final void zzb(long v, boolean z) {
    }
}

