package com.google.android.gms.measurement.internal;

final class zzjb implements Runnable {
    private final boolean zza;
    private final zzkz zzb;
    private final zzm zzc;
    private final zziz zzd;

    zzjb(zziz zziz0, boolean z, zzkz zzkz0, zzm zzm0) {
    }

    @Override
    public final void run() {
        zzfb zzfb0 = zziz.zzd(this.zzd);
        if(zzfb0 == null) {
            this.zzd.zzr().zzf().zza("Discarding data. Failed to set user property");
            return;
        }
        this.zzd.zza(zzfb0, (this.zza ? null : this.zzb), this.zzc);
        zziz.zze(this.zzd);
    }
}

