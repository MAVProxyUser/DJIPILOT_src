package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

class zzft extends BroadcastReceiver {
    private static final String zza;
    private final zzks zzb;
    private boolean zzc;
    private boolean zzd;

    static {
    }

    zzft(zzks zzks0) {
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        this.zzb.zzk();
        String s = intent0.getAction();
        this.zzb.zzr().zzx().zza("NetworkBroadcastReceiver received action", s);
        if("android.net.conn.CONNECTIVITY_CHANGE".equals(s)) {
            boolean z = this.zzb.zzd().zzf();
            if(this.zzd != z) {
                this.zzd = z;
                this.zzb.zzq().zza(new zzfw(this, z));
            }
            return;
        }
        this.zzb.zzr().zzi().zza("NetworkBroadcastReceiver received unknown action", s);
    }

    static zzks zza(zzft zzft0) {
    }

    public final void zza() {
    }

    public final void zzb() {
    }
}

