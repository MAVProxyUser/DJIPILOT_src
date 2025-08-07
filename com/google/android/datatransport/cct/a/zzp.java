package com.google.android.datatransport.cct.a;

public abstract class zzp {
    public static abstract class zza {
        public abstract zza zza(com.google.android.datatransport.cct.a.zza arg1);

        public abstract zza zza(zzb arg1);

        public abstract zzp zza();
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class zzb extends Enum {
        public static final enum zzb zza;
        public static final enum zzb zzb;

        static {
        }

        private zzb(String s, int v, int v1) {
        }
    }

    public static zza zza() {
        return new com.google.android.datatransport.cct.a.zzg.zza();
    }

    public abstract com.google.android.datatransport.cct.a.zza zzb();

    public abstract zzb zzc();
}

