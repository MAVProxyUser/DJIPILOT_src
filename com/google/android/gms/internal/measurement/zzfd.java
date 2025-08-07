package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;

public abstract class zzfd extends zzdl {
    public static final class zza extends zzdp {
        private final zzfd zza;

        public zza(zzfd zzfd0) {
        }
    }

    public static class zzb extends zzdn {
        protected zzfd zza;
        protected boolean zzb;
        private final zzfd zzc;

        protected zzb(zzfd zzfd0) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzdn
        public Object clone() throws CloneNotSupportedException {
        }

        private static void zza(zzfd zzfd0, zzfd zzfd1) {
            zzgz.zza().zza(zzfd0).zzb(zzfd0, zzfd1);
        }

        @Override  // com.google.android.gms.internal.measurement.zzdn
        protected final zzdn zza(zzdl zzdl0) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzdn
        public final zzdn zza(zzeg zzeg0, zzeq zzeq0) throws IOException {
        }

        @Override  // com.google.android.gms.internal.measurement.zzdn
        public final zzdn zza(byte[] arr_b, int v, int v1) throws zzfo {
        }

        @Override  // com.google.android.gms.internal.measurement.zzdn
        public final zzdn zza(byte[] arr_b, int v, int v1, zzeq zzeq0) throws zzfo {
        }

        public final zzb zza(zzfd zzfd0) {
        }

        private final zzb zzb(zzeg zzeg0, zzeq zzeq0) throws IOException {
            if(this.zzb) {
                this.zzq();
                this.zzb = false;
            }
            try {
                zzgz.zza().zza(this.zza).zza(this.zza, zzel.zza(zzeg0), zzeq0);
                return this;
            }
            catch(RuntimeException runtimeException0) {
                if((runtimeException0.getCause() instanceof IOException)) {
                    throw (IOException)runtimeException0.getCause();
                }
                throw runtimeException0;
            }
        }

        private final zzb zzb(byte[] arr_b, int v, int v1, zzeq zzeq0) throws zzfo {
            if(this.zzb) {
                this.zzq();
                this.zzb = false;
            }
            try {
                zzgz.zza().zza(this.zza).zza(this.zza, arr_b, 0, v1, new zzdt(zzeq0));
                return this;
            }
            catch(zzfo zzfo0) {
                throw zzfo0;
            }
            catch(IndexOutOfBoundsException unused_ex) {
                throw zzfo.zza();
            }
            catch(IOException iOException0) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", iOException0);
            }
        }

        @Override  // com.google.android.gms.internal.measurement.zzgq
        public final boolean zzbl() {
        }

        @Override  // com.google.android.gms.internal.measurement.zzgq
        public final zzgo zzbt() {
            return this.zzc;
        }

        @Override  // com.google.android.gms.internal.measurement.zzdn
        public final zzdn zzp() {
        }

        protected void zzq() {
        }

        public zzfd zzr() {
        }

        public final zzfd zzs() {
        }

        @Override  // com.google.android.gms.internal.measurement.zzgn
        public zzgo zzt() {
        }

        @Override  // com.google.android.gms.internal.measurement.zzgn
        public zzgo zzu() {
        }
    }

    static final class zzc implements zzey {
        @Override
        public final int compareTo(Object object0) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzey
        public final int zza() {
        }

        @Override  // com.google.android.gms.internal.measurement.zzey
        public final zzgn zza(zzgn zzgn0, zzgo zzgo0) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzey
        public final zzgt zza(zzgt zzgt0, zzgt zzgt1) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzey
        public final zzim zzb() {
        }

        @Override  // com.google.android.gms.internal.measurement.zzey
        public final zzip zzc() {
        }

        @Override  // com.google.android.gms.internal.measurement.zzey
        public final boolean zzd() {
            throw new NoSuchMethodError();
        }

        @Override  // com.google.android.gms.internal.measurement.zzey
        public final boolean zze() {
        }
    }

    public static abstract class zzd extends zzfd implements zzgq {
        protected zzew zzc;

        final zzew zza() {
        }
    }

    public static final class zze {
        public static final enum int zza;
        public static final enum int zzb;
        public static final enum int zzc;
        public static final enum int zzd;
        public static final enum int zze;
        public static final enum int zzf;
        public static final enum int zzg;
        public static final enum int zzh;
        public static final enum int zzi;
        public static final enum int zzj;
        public static final enum int zzk;
        private static final int[] zzl;
        private static final int[] zzm;
        private static final int[] zzn;

        static {
        }

        public static int[] zza() {
            return (int[])zze.zzl.clone();
        }
    }

    public static final class zzf extends zzer {
    }

    protected zzhy zzb;
    private int zzc;
    private static Map zzd;

    static {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        if(this.zza != 0) {
            return this.zza;
        }
        this.zza = zzgz.zza().zza(this).zza(this);
        return this.zza;
    }

    @Override
    public String toString() {
    }

    static zzfd zza(Class class0) {
    }

    protected static zzfl zza(zzfl zzfl0) {
    }

    protected static zzfm zza(zzfm zzfm0) {
    }

    protected static Object zza(zzgo zzgo0, String s, Object[] arr_object) {
        return new zzhb(zzgo0, s, arr_object);
    }

    static Object zza(Method method0, Object object0, Object[] arr_object) {
    }

    protected static void zza(Class class0, zzfd zzfd0) {
    }

    protected static final boolean zza(zzfd zzfd0, boolean z) {
    }

    protected abstract Object zza(int arg1, Object arg2, Object arg3);

    @Override  // com.google.android.gms.internal.measurement.zzgo
    public final void zza(zzen zzen0) throws IOException {
        zzep zzep0 = zzep.zza(zzen0);
        zzgz.zza().zza(this).zza(this, zzep0);
    }

    @Override  // com.google.android.gms.internal.measurement.zzdl
    final int zzbj() {
    }

    protected final zzb zzbk() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzgq
    public final boolean zzbl() {
    }

    public final zzb zzbm() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzgo
    public final int zzbn() {
    }

    protected static zzfj zzbo() {
    }

    protected static zzfm zzbp() {
    }

    protected static zzfl zzbq() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzgo
    public final zzgn zzbr() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzgo
    public final zzgn zzbs() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzgq
    public final zzgo zzbt() {
        return (zzfd)this.zza(zze.zzf, null, null);
    }

    @Override  // com.google.android.gms.internal.measurement.zzdl
    final void zzc(int v) {
    }
}

