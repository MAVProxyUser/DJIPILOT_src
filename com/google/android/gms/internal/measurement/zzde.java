package com.google.android.gms.internal.measurement;

final class zzde implements zzcz {
    private volatile zzcz zza;
    private volatile boolean zzb;
    private Object zzc;

    zzde(zzcz zzcz0) {
    }

    @Override
    public final String toString() {
        zzcz zzcz0 = this.zza;
        if(zzcz0 == null) {
            zzcz0 = "<supplier that returned " + this.zzc + ">";
        }
        return "Suppliers.memoize(" + zzcz0 + ")";
    }

    @Override  // com.google.android.gms.internal.measurement.zzcz
    public final Object zza() {
        if(!this.zzb) {
            synchronized(this) {
                if(!this.zzb) {
                    Object object0 = this.zza.zza();
                    this.zzc = object0;
                    this.zzb = true;
                    this.zza = null;
                    return object0;
                }
                return this.zzc;
            }
        }
        return this.zzc;
    }
}

