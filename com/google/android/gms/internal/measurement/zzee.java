package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.nio.charset.Charset;

class zzee extends zzef {
    protected final byte[] zzb;

    zzee(byte[] arr_b) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdu
    public final boolean equals(Object object0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdu
    public byte zza(int v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdu
    public int zza() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdu
    protected final int zza(int v, int v1, int v2) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdu
    public final zzdu zza(int v, int v1) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdu
    protected final String zza(Charset charset0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdu
    final void zza(zzdv zzdv0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzef
    final boolean zza(zzdu zzdu0, int v, int v1) {
        if(v1 <= zzdu0.zza()) {
            if(v1 <= zzdu0.zza()) {
                if((zzdu0 instanceof zzee)) {
                    byte[] arr_b = this.zzb;
                    byte[] arr_b1 = ((zzee)zzdu0).zzb;
                    int v2 = this.zze() + v1;
                    int v3 = this.zze();
                    for(int v4 = ((zzee)zzdu0).zze(); v3 < v2; ++v4) {
                        if(arr_b[v3] != arr_b1[v4]) {
                            return false;
                        }
                        ++v3;
                    }
                    return true;
                }
                return zzdu0.zza(0, v1).equals(this.zza(0, v1));
            }
            throw new IllegalArgumentException("Ran off end of other: 0, " + v1 + ", " + zzdu0.zza());
        }
        throw new IllegalArgumentException("Length too large: " + v1 + this.zza());
    }

    @Override  // com.google.android.gms.internal.measurement.zzdu
    byte zzb(int v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzdu
    public final boolean zzc() {
    }

    protected int zze() {
    }
}

