package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Map;

public class zzeq {
    static final class zza {
        private final Object zza;
        private final int zzb;

        zza(Object object0, int v) {
        }

        @Override
        public final boolean equals(Object object0) {
        }

        @Override
        public final int hashCode() {
            return System.identityHashCode(this.zza) * 0xFFFF + this.zzb;
        }
    }

    private static volatile boolean zza;
    private static boolean zzb;
    private static volatile zzeq zzc;
    private static volatile zzeq zzd;
    private static final zzeq zze;
    private final Map zzf;

    static {
        zzeq.zze = new zzeq(true);
    }

    zzeq() {
    }

    private zzeq(boolean z) {
        this.zzf = Collections.emptyMap();
    }

    public static zzeq zza() {
        zzeq zzeq0 = zzeq.zzc;
        if(zzeq0 == null) {
            Class class0 = zzeq.class;
            synchronized(class0) {
                zzeq0 = zzeq.zzc;
                if(zzeq0 == null) {
                    zzeq0 = zzeq.zze;
                    zzeq.zzc = zzeq0;
                }
                return zzeq0;
            }
        }
        return zzeq0;
    }

    public final zzf zza(zzgo zzgo0, int v) {
        zza zzeq$zza0 = new zza(zzgo0, v);
        return (zzf)this.zzf.get(zzeq$zza0);
    }

    public static zzeq zzb() {
    }
}

