package com.google.android.gms.measurement.internal;

abstract class zzkp extends zzkq {
    private boolean zzb;

    zzkp(zzks zzks0) {
        super(zzks0);
        this.zza.zza(this);
    }

    final boolean zzaj() {
    }

    protected final void zzak() {
        if(this.zzaj()) {
            return;
        }
        throw new IllegalStateException("Not initialized");
    }

    public final void zzal() {
        if(!this.zzb) {
            this.zze();
            this.zza.zzp();
            this.zzb = true;
            return;
        }
        throw new IllegalStateException("Can\'t initialize twice");
    }

    protected abstract boolean zze();
}

