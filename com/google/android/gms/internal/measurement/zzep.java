package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;
import java.util.Map;

final class zzep implements zzis {
    private final zzen zza;

    private zzep(zzen zzen0) {
    }

    public static zzep zza(zzen zzen0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final int zza() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zza(int v) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zza(int v, double f) throws IOException {
        this.zza.zza(v, f);
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zza(int v, float f) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zza(int v, int v1) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zza(int v, long v1) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zza(int v, zzdu zzdu0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zza(int v, zzgf zzgf0, Map map0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zza(int v, Object object0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zza(int v, Object object0, zzhd zzhd0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zza(int v, String s) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zza(int v, List list0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zza(int v, List list0, zzhd zzhd0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zza(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zza(int v, boolean z) throws IOException {
        this.zza.zza(v, z);
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzb(int v) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzb(int v, int v1) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzb(int v, long v1) throws IOException {
        this.zza.zzc(v, v1);
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzb(int v, Object object0, zzhd zzhd0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzb(int v, List list0) throws IOException {
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            zzdu zzdu0 = (zzdu)list0.get(v1);
            this.zza.zza(v, zzdu0);
        }
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzb(int v, List list0, zzhd zzhd0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzb(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzc(int v, int v1) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzc(int v, long v1) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzc(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzd(int v, int v1) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzd(int v, long v1) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzd(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zze(int v, int v1) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zze(int v, long v1) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zze(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzf(int v, int v1) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzf(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzg(int v, List list0, boolean z) throws IOException {
        int v1 = 0;
        if(z) {
            this.zza.zza(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += zzen.zzb(((Double)list0.get(v2)).doubleValue());
            }
            this.zza.zzb(v3);
            while(v1 < list0.size()) {
                double f = (double)(((Double)list0.get(v1)));
                this.zza.zza(f);
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            double f1 = (double)(((Double)list0.get(v1)));
            this.zza.zza(v, f1);
            ++v1;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzh(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzi(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzj(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzk(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzl(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzm(int v, List list0, boolean z) throws IOException {
        int v1 = 0;
        if(z) {
            this.zza.zza(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += zzen.zzh(((Integer)list0.get(v2)).intValue());
            }
            this.zza.zzb(v3);
            while(v1 < list0.size()) {
                int v4 = (int)(((Integer)list0.get(v1)));
                this.zza.zzc(v4);
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            int v5 = (int)(((Integer)list0.get(v1)));
            this.zza.zzd(v, v5);
            ++v1;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.zzis
    public final void zzn(int v, List list0, boolean z) throws IOException {
    }
}

