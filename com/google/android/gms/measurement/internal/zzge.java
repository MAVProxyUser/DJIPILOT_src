package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

public final class zzge implements ServiceConnection {
    final zzgb zza;
    private final String zzb;

    zzge(zzgb zzgb0, String s) {
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName0) {
        this.zza.zza.zzr().zzx().zza("Install Referrer Service disconnected");
    }

    static String zza(zzge zzge0) {
    }
}

