package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences.OnSharedPreferenceChangeListener;
import android.content.SharedPreferences;
import android.os.StrictMode.ThreadPolicy;
import android.os.StrictMode;
import java.util.List;
import java.util.Map;

public final class zzcu implements zzcb {
    private static final Map zza;
    private final SharedPreferences zzb;
    private final SharedPreferences.OnSharedPreferenceChangeListener zzc;
    private final Object zzd;
    private volatile Map zze;
    private final List zzf;

    static {
    }

    private zzcu(SharedPreferences sharedPreferences0) {
    }

    static zzcu zza(Context context0, String s) {
    }

    static void zza() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzcb
    public final Object zza(String s) {
        Map map1;
        StrictMode.ThreadPolicy strictMode$ThreadPolicy0;
        Map map0 = this.zze;
        if(map0 == null) {
            Object object0 = this.zzd;
            synchronized(object0) {
                map0 = this.zze;
                if(map0 == null) {
                    strictMode$ThreadPolicy0 = StrictMode.allowThreadDiskReads();
                    goto label_7;
                }
                return map0 == null ? null : map0.get(s);
                try {
                label_7:
                    map1 = this.zzb.getAll();
                    this.zze = map1;
                }
                catch(Throwable throwable1) {
                    StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
                    throw throwable1;
                }
                StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
                map0 = map1;
                return map0 == null ? null : map0.get(s);
            }
        }
        return map0 == null ? null : map0.get(s);
    }

    final void zza(SharedPreferences sharedPreferences0, String s) {
    }

    private static SharedPreferences zzb(Context context0, String s) {
    }
}

