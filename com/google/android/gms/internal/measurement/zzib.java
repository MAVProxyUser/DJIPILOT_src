package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

final class zzib {
    static final class zza extends zzd {
        zza(Unsafe unsafe0) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final byte zza(Object object0, long v) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final void zza(Object object0, long v, byte b) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final void zza(Object object0, long v, double f) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final void zza(Object object0, long v, float f) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final void zza(Object object0, long v, boolean z) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final boolean zzb(Object object0, long v) {
            return zzib.zza ? zzib.zzi(object0, v) : zzib.zzj(object0, v);
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final float zzc(Object object0, long v) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final double zzd(Object object0, long v) {
            return Double.longBitsToDouble(this.zzf(object0, v));
        }
    }

    static final class zzb extends zzd {
        zzb(Unsafe unsafe0) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final byte zza(Object object0, long v) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final void zza(Object object0, long v, byte b) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final void zza(Object object0, long v, double f) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final void zza(Object object0, long v, float f) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final void zza(Object object0, long v, boolean z) {
            this.zza.putBoolean(object0, v, z);
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final boolean zzb(Object object0, long v) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final float zzc(Object object0, long v) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final double zzd(Object object0, long v) {
            return this.zza.getDouble(object0, v);
        }
    }

    static final class zzc extends zzd {
        zzc(Unsafe unsafe0) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final byte zza(Object object0, long v) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final void zza(Object object0, long v, byte b) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final void zza(Object object0, long v, double f) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final void zza(Object object0, long v, float f) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final void zza(Object object0, long v, boolean z) {
            if(zzib.zza) {
                zzib.zzd(object0, v, z);
                return;
            }
            zzib.zzc(object0, v, z);
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final boolean zzb(Object object0, long v) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final float zzc(Object object0, long v) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzib$zzd
        public final double zzd(Object object0, long v) {
        }
    }

    static abstract class zzd {
        Unsafe zza;

        zzd(Unsafe unsafe0) {
        }

        public abstract byte zza(Object arg1, long arg2);

        public abstract void zza(Object arg1, long arg2, byte arg3);

        public abstract void zza(Object arg1, long arg2, double arg3);

        public abstract void zza(Object arg1, long arg2, float arg3);

        public final void zza(Object object0, long v, int v1) {
        }

        public final void zza(Object object0, long v, long v1) {
        }

        public abstract void zza(Object arg1, long arg2, boolean arg3);

        public abstract boolean zzb(Object arg1, long arg2);

        public abstract float zzc(Object arg1, long arg2);

        public abstract double zzd(Object arg1, long arg2);

        public final int zze(Object object0, long v) {
        }

        public final long zzf(Object object0, long v) {
        }
    }

    static final boolean zza;
    private static final Logger zzb;
    private static final Unsafe zzc;
    private static final Class zzd;
    private static final boolean zze;
    private static final boolean zzf;
    private static final zzd zzg;
    private static final boolean zzh;
    private static final boolean zzi;
    private static final long zzj;
    private static final long zzk;
    private static final long zzl;
    private static final long zzm;
    private static final long zzn;
    private static final long zzo;
    private static final long zzp;
    private static final long zzq;
    private static final long zzr;
    private static final long zzs;
    private static final long zzt;
    private static final long zzu;
    private static final long zzv;
    private static final long zzw;
    private static final int zzx;

    static {
    }

    static byte zza(byte[] arr_b, long v) {
    }

    static int zza(Object object0, long v) {
    }

    static Object zza(Class class0) {
    }

    private static Field zza(Class class0, String s) {
    }

    static void zza(Object object0, long v, byte b) {
    }

    static void zza(Object object0, long v, double f) {
    }

    static void zza(Object object0, long v, float f) {
    }

    static void zza(Object object0, long v, int v1) {
    }

    static void zza(Object object0, long v, long v1) {
    }

    static void zza(Object object0, long v, Object object1) {
        zzib.zzg.zza.putObject(object0, v, object1);
    }

    static void zza(Object object0, long v, boolean z) {
        zzib.zzg.zza(object0, v, z);
    }

    static void zza(byte[] arr_b, long v, byte b) {
    }

    static boolean zza() {
    }

    private static int zzb(Class class0) {
    }

    static long zzb(Object object0, long v) {
    }

    static void zzb(Object object0, long v, byte b) {
    }

    static boolean zzb() {
    }

    private static int zzc(Class class0) {
    }

    static Unsafe zzc() {
    }

    private static void zzc(Object object0, long v, byte b) {
    }

    static void zzc(Object object0, long v, boolean z) {
    }

    static boolean zzc(Object object0, long v) {
    }

    static float zzd(Object object0, long v) {
        return zzib.zzg.zzc(object0, v);
    }

    private static void zzd(Object object0, long v, byte b) {
    }

    private static void zzd(Object object0, long v, boolean z) {
        zzib.zzc(object0, v, ((byte)z));
    }

    private static boolean zzd() {
        Unsafe unsafe0 = zzib.zzc;
        if(unsafe0 == null) {
            return false;
        }
        try {
            Class class0 = unsafe0.getClass();
            class0.getMethod("objectFieldOffset", Field.class);
            class0.getMethod("arrayBaseOffset", Class.class);
            class0.getMethod("arrayIndexScale", Class.class);
            class0.getMethod("getInt", Object.class, Long.TYPE);
            class0.getMethod("putInt", Object.class, Long.TYPE, Integer.TYPE);
            class0.getMethod("getLong", Object.class, Long.TYPE);
            class0.getMethod("putLong", Object.class, Long.TYPE, Long.TYPE);
            class0.getMethod("getObject", Object.class, Long.TYPE);
            class0.getMethod("putObject", Object.class, Long.TYPE, Object.class);
            if(zzdr.zza()) {
                return true;
            }
            class0.getMethod("getByte", Object.class, Long.TYPE);
            class0.getMethod("putByte", Object.class, Long.TYPE, Byte.TYPE);
            class0.getMethod("getBoolean", Object.class, Long.TYPE);
            class0.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE);
            class0.getMethod("getFloat", Object.class, Long.TYPE);
            class0.getMethod("putFloat", Object.class, Long.TYPE, Float.TYPE);
            class0.getMethod("getDouble", Object.class, Long.TYPE);
            class0.getMethod("putDouble", Object.class, Long.TYPE, Double.TYPE);
            return true;
        }
        catch(Throwable throwable0) {
            zzib.zzb.logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "supportsUnsafeArrayOperations", "platform method missing - proto runtime falling back to safer methods: " + throwable0);
            return false;
        }
    }

    private static boolean zzd(Class class0) {
    }

    static double zze(Object object0, long v) {
        return zzib.zzg.zzd(object0, v);
    }

    private static void zze(Object object0, long v, boolean z) {
    }

    private static boolean zze() {
    }

    static Object zzf(Object object0, long v) {
    }

    private static Field zzf() {
    }

    static byte zzg(Object object0, long v) {
        return zzib.zzk(object0, v);
    }

    static byte zzh(Object object0, long v) {
    }

    static boolean zzi(Object object0, long v) {
    }

    static boolean zzj(Object object0, long v) {
    }

    private static byte zzk(Object object0, long v) {
    }

    private static byte zzl(Object object0, long v) {
    }

    private static boolean zzm(Object object0, long v) {
    }

    private static boolean zzn(Object object0, long v) {
    }
}

