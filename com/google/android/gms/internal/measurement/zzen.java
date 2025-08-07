package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.logging.Logger;

public abstract class zzen extends zzdv {
    public static final class zza extends IOException {
        zza() {
        }

        zza(String s, Throwable throwable0) {
        }

        zza(Throwable throwable0) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", throwable0);
        }
    }

    static final class zzb extends zzen {
        private final byte[] zzb;
        private final int zzc;
        private final int zzd;
        private int zze;

        zzb(byte[] arr_b, int v, int v1) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final int zza() {
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zza(byte b) throws IOException {
            try {
                int v = this.zze;
                this.zze = v + 1;
                this.zzb[v] = b;
                return;
            }
            catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", ((int)this.zze), ((int)this.zzd), ((int)1)), indexOutOfBoundsException0);
            }
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zza(int v) throws IOException {
            if(v >= 0) {
                this.zzb(v);
                return;
            }
            this.zza(((long)v));
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zza(int v, int v1) throws IOException {
            this.zzb(v << 3 | v1);
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zza(int v, long v1) throws IOException {
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zza(int v, zzdu zzdu0) throws IOException {
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zza(int v, zzgo zzgo0) throws IOException {
            this.zza(1, 3);
            this.zzc(2, v);
            this.zza(3, 2);
            this.zza(zzgo0);
            this.zza(1, 4);
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        final void zza(int v, zzgo zzgo0, zzhd zzhd0) throws IOException {
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zza(int v, String s) throws IOException {
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zza(int v, boolean z) throws IOException {
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zza(long v) throws IOException {
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zza(zzdu zzdu0) throws IOException {
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zza(zzgo zzgo0) throws IOException {
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zza(String s) throws IOException {
        }

        @Override  // com.google.android.gms.internal.measurement.zzdv
        public final void zza(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zzb(int v) throws IOException {
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zzb(int v, int v1) throws IOException {
            this.zza(v, 0);
            this.zza(v1);
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zzb(int v, zzdu zzdu0) throws IOException {
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zzb(byte[] arr_b, int v, int v1) throws IOException {
        }

        private final void zzc(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zzc(int v, int v1) throws IOException {
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zzc(int v, long v1) throws IOException {
            this.zza(v, 1);
            this.zzc(v1);
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zzc(long v) throws IOException {
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zzd(int v) throws IOException {
        }

        @Override  // com.google.android.gms.internal.measurement.zzen
        public final void zze(int v, int v1) throws IOException {
        }
    }

    zzep zza;
    private static final Logger zzb;
    private static final boolean zzc;

    static {
    }

    private zzen() {
    }

    zzen(zzem zzem0) {
    }

    public static int zza(int v, zzft zzft0) {
    }

    public static int zza(zzft zzft0) {
    }

    static int zza(zzgo zzgo0, zzhd zzhd0) {
        int v = ((zzdl)zzgo0).zzbj();
        if(v == -1) {
            v = zzhd0.zzb(((zzdl)zzgo0));
            ((zzdl)zzgo0).zzc(v);
        }
        return zzen.zzg(v) + v;
    }

    public static zzen zza(byte[] arr_b) {
    }

    public abstract int zza();

    public abstract void zza(byte arg1) throws IOException;

    public final void zza(double f) throws IOException {
    }

    public final void zza(float f) throws IOException {
    }

    public abstract void zza(int arg1) throws IOException;

    public final void zza(int v, double f) throws IOException {
    }

    public final void zza(int v, float f) throws IOException {
    }

    public abstract void zza(int arg1, int arg2) throws IOException;

    public abstract void zza(int arg1, long arg2) throws IOException;

    public abstract void zza(int arg1, zzdu arg2) throws IOException;

    public abstract void zza(int arg1, zzgo arg2) throws IOException;

    abstract void zza(int arg1, zzgo arg2, zzhd arg3) throws IOException;

    public abstract void zza(int arg1, String arg2) throws IOException;

    public abstract void zza(int arg1, boolean arg2) throws IOException;

    public abstract void zza(long arg1) throws IOException;

    public abstract void zza(zzdu arg1) throws IOException;

    public abstract void zza(zzgo arg1) throws IOException;

    public abstract void zza(String arg1) throws IOException;

    final void zza(String s, zzih zzih0) throws IOException {
    }

    public final void zza(boolean z) throws IOException {
    }

    public static int zzb(double f) {
    }

    public static int zzb(float f) {
    }

    public static int zzb(int v, double f) {
    }

    public static int zzb(int v, float f) {
        return zzen.zze(v) + 4;
    }

    public static int zzb(int v, zzft zzft0) {
        return 2 + zzen.zzg(2, v) + zzen.zza(3, zzft0);
    }

    public static int zzb(int v, zzgo zzgo0) {
    }

    static int zzb(int v, zzgo zzgo0, zzhd zzhd0) {
    }

    public static int zzb(int v, String s) {
    }

    public static int zzb(int v, boolean z) {
        return zzen.zze(v) + 1;
    }

    public static int zzb(zzdu zzdu0) {
    }

    public static int zzb(zzgo zzgo0) {
    }

    public static int zzb(String s) {
        int v;
        try {
            v = zzie.zza(s);
            return zzen.zzg(v) + v;
        }
        catch(zzih unused_ex) {
            v = s.getBytes(zzff.zza).length;
            return zzen.zzg(v) + v;
        }
    }

    public static int zzb(boolean z) {
    }

    public static int zzb(byte[] arr_b) {
    }

    public final void zzb() {
    }

    public abstract void zzb(int arg1) throws IOException;

    public abstract void zzb(int arg1, int arg2) throws IOException;

    public final void zzb(int v, long v1) throws IOException {
        this.zza(v, zzen.zzi(v1));
    }

    public abstract void zzb(int arg1, zzdu arg2) throws IOException;

    public final void zzb(long v) throws IOException {
    }

    abstract void zzb(byte[] arg1, int arg2, int arg3) throws IOException;

    public static int zzc(int v, zzdu zzdu0) {
    }

    static int zzc(int v, zzgo zzgo0, zzhd zzhd0) {
    }

    public static int zzc(zzgo zzgo0) {
    }

    static boolean zzc() {
    }

    public final void zzc(int v) throws IOException {
    }

    public abstract void zzc(int arg1, int arg2) throws IOException;

    public abstract void zzc(int arg1, long arg2) throws IOException;

    public abstract void zzc(long arg1) throws IOException;

    public static int zzd(int v, long v1) {
    }

    public static int zzd(int v, zzdu zzdu0) {
    }

    public static int zzd(long v) {
    }

    public abstract void zzd(int arg1) throws IOException;

    public final void zzd(int v, int v1) throws IOException {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static int zze(int v) {
        return zzen.zzg(v << 3);
    }

    public static int zze(int v, long v1) {
    }

    public static int zze(long v) {
    }

    public abstract void zze(int arg1, int arg2) throws IOException;

    public static int zzf(int v) {
        return v < 0 ? 10 : zzen.zzg(v);
    }

    public static int zzf(int v, int v1) {
    }

    public static int zzf(int v, long v1) {
    }

    public static int zzf(long v) {
        return zzen.zze(zzen.zzi(v));
    }

    public static int zzg(int v) {
    }

    public static int zzg(int v, int v1) {
    }

    public static int zzg(int v, long v1) {
        return zzen.zze(v) + 8;
    }

    public static int zzg(long v) {
    }

    public static int zzh(int v) {
    }

    public static int zzh(int v, int v1) {
    }

    public static int zzh(int v, long v1) {
        return zzen.zze(v) + 8;
    }

    public static int zzh(long v) {
    }

    public static int zzi(int v) {
    }

    public static int zzi(int v, int v1) {
    }

    private static long zzi(long v) {
    }

    public static int zzj(int v) {
        return 4;
    }

    public static int zzj(int v, int v1) {
        return zzen.zze(v) + 4;
    }

    public static int zzk(int v) {
    }

    public static int zzk(int v, int v1) {
    }

    @Deprecated
    public static int zzl(int v) {
        return zzen.zzg(v);
    }

    private static int zzm(int v) {
    }
}

