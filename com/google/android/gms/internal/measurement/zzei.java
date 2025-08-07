package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;

final class zzei extends zzeg {
    private final byte[] zzd;
    private final boolean zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;

    private zzei(byte[] arr_b, int v, int v1, boolean z) {
    }

    zzei(byte[] arr_b, int v, int v1, boolean z, zzej zzej0) {
        this(arr_b, v, v1, z);
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final int zza() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final void zza(int v) throws zzfo {
    }

    private final byte zzaa() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final double zzb() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final boolean zzb(int v) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final float zzc() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final int zzc(int v) throws zzfo {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final long zzd() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final void zzd(int v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final long zze() throws IOException {
        return this.zzw();
    }

    private final void zzf(int v) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final int zzf() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final long zzg() throws IOException {
        return this.zzy();
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final int zzh() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final boolean zzi() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final String zzj() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final String zzk() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final zzdu zzl() throws IOException {
        int v = this.zzv();
        if(v > 0) {
            int v1 = this.zzh;
            if(v <= this.zzf - v1) {
                zzdu zzdu0 = zzdu.zza(this.zzd, v1, v);
                this.zzh += v;
                return zzdu0;
            }
        }
        if(v == 0) {
            return zzdu.zza;
        }
        if(v > 0) {
            int v2 = this.zzh;
            if(v <= this.zzf - v2) {
                this.zzh = v + v2;
                return zzdu.zza(Arrays.copyOfRange(this.zzd, v2, this.zzh));
            }
        }
        if(v <= 0) {
            if(v == 0) {
                return zzdu.zza(zzff.zzb);
            }
            throw zzfo.zzb();
        }
        throw zzfo.zza();
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final int zzm() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final int zzn() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final int zzo() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final long zzp() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final int zzq() throws IOException {
        return zzei.zze(this.zzv());
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final long zzr() throws IOException {
        return zzei.zza(this.zzw());
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    final long zzs() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final boolean zzt() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzeg
    public final int zzu() {
    }

    private final int zzv() throws IOException {
    }

    private final long zzw() throws IOException {
        long v14;
        long v12;
        long v8;
        int v5;
        int v = this.zzh;
        int v1 = this.zzf;
        if(v1 != v) {
            byte[] arr_b = this.zzd;
            int v2 = arr_b[v];
            if(v2 >= 0) {
                this.zzh = v + 1;
                return (long)v2;
            }
            if(v1 - (v + 1) >= 9) {
                int v3 = v + 2;
                int v4 = v2 ^ arr_b[v + 1] << 7;
                if(v4 < 0) {
                    v5 = v4 ^ 0xFFFFFF80;
                    this.zzh = v3;
                    return (long)v5;
                }
                int v6 = v3 + 1;
                int v7 = v4 ^ arr_b[v3] << 14;
                if(v7 >= 0) {
                    v3 = v6;
                    v8 = (long)(v7 ^ 0x3F80);
                }
                else {
                    v3 = v6 + 1;
                    int v9 = v7 ^ arr_b[v6] << 21;
                    if(v9 < 0) {
                        v5 = v9 ^ 0xFFE03F80;
                        this.zzh = v3;
                        return (long)v5;
                    }
                    int v10 = v3 + 1;
                    long v11 = ((long)v9) ^ ((long)arr_b[v3]) << 28;
                    if(v11 >= 0L) {
                        v12 = 0xFE03F80L;
                        v8 = v11 ^ v12;
                        v3 = v10;
                        this.zzh = v3;
                        return v8;
                    }
                    v3 = v10 + 1;
                    long v13 = v11 ^ ((long)arr_b[v10]) << 35;
                    if(v13 < 0L) {
                        v14 = 0xFFFFFFF80FE03F80L;
                        v8 = v13 ^ v14;
                        this.zzh = v3;
                        return v8;
                    }
                    v10 = v3 + 1;
                    v11 = v13 ^ ((long)arr_b[v3]) << 42;
                    if(v11 >= 0L) {
                        v12 = 0x3F80FE03F80L;
                        v8 = v11 ^ v12;
                        v3 = v10;
                        this.zzh = v3;
                        return v8;
                    }
                    v3 = v10 + 1;
                    v13 = v11 ^ ((long)arr_b[v10]) << 49;
                    if(v13 < 0L) {
                        v14 = 0xFFFE03F80FE03F80L;
                        v8 = v13 ^ v14;
                        this.zzh = v3;
                        return v8;
                    }
                    int v15 = v3 + 1;
                    long v16 = v13 ^ ((long)arr_b[v3]) << 56 ^ 0xFE03F80FE03F80L;
                    if(v16 < 0L) {
                        v3 = v15 + 1;
                        if(((long)arr_b[v15]) < 0L) {
                            return this.zzs();
                        }
                    }
                    else {
                        v3 = v15;
                    }
                    v8 = v16;
                }
                this.zzh = v3;
                return v8;
            }
        }
        return this.zzs();
    }

    private final int zzx() throws IOException {
    }

    private final long zzy() throws IOException {
        int v = this.zzh;
        if(this.zzf - v >= 8) {
            this.zzh = v + 8;
            return (((long)this.zzd[v + 7]) & 0xFFL) << 56 | (((long)this.zzd[v]) & 0xFFL | (((long)this.zzd[v + 1]) & 0xFFL) << 8 | (((long)this.zzd[v + 2]) & 0xFFL) << 16 | (((long)this.zzd[v + 3]) & 0xFFL) << 24 | (((long)this.zzd[v + 4]) & 0xFFL) << 0x20 | (((long)this.zzd[v + 5]) & 0xFFL) << 40 | (((long)this.zzd[v + 6]) & 0xFFL) << 0x30);
        }
        throw zzfo.zza();
    }

    private final void zzz() {
    }
}

