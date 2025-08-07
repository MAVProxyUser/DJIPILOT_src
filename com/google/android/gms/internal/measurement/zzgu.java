package com.google.android.gms.internal.measurement;

import java.io.IOException;

final class zzgu implements zzhd {
    private final zzgo zza;
    private final zzhv zzb;
    private final boolean zzc;
    private final zzes zzd;

    private zzgu(zzhv zzhv0, zzes zzes0, zzgo zzgo0) {
        this.zzb = zzhv0;
        this.zzc = zzes0.zza(zzgo0);
        this.zzd = zzes0;
        this.zza = zzgo0;
    }

    static zzgu zza(zzhv zzhv0, zzes zzes0, zzgo zzgo0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final int zza(Object object0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final Object zza() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final void zza(Object object0, zzhe zzhe0, zzeq zzeq0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final void zza(Object object0, zzis zzis0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final void zza(Object object0, byte[] arr_b, int v, int v1, zzdt zzdt0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final boolean zza(Object object0, Object object1) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final int zzb(Object object0) {
        Object object1 = this.zzb.zzb(object0);
        int v = this.zzb.zze(object1);
        return this.zzc ? v + this.zzd.zza(object0).zzg() : v;
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final void zzb(Object object0, Object object1) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final void zzc(Object object0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final boolean zzd(Object object0) {
    }
}

