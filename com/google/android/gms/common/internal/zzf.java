package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.HashMap;
import java.util.Set;

final class zzf implements ServiceConnection {
    private ComponentName mComponentName;
    private int mState;
    private IBinder zzcz;
    private final Set zzdz;
    private boolean zzea;
    private final zza zzeb;
    private final zze zzec;

    public zzf(zze zze0, zza gmsClientSupervisor$zza0) {
    }

    public final IBinder getBinder() {
    }

    public final ComponentName getComponentName() {
    }

    public final int getState() {
    }

    public final boolean isBound() {
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
        HashMap hashMap0 = this.zzec.zzdu;
        synchronized(hashMap0) {
            this.zzec.mHandler.removeMessages(1, this.zzeb);
            this.zzcz = iBinder0;
            this.mComponentName = componentName0;
            for(Object object0: this.zzdz) {
                ((ServiceConnection)object0).onServiceConnected(componentName0, iBinder0);
            }
            this.mState = 1;
            return;
        }
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName0) {
    }

    public final void zza(ServiceConnection serviceConnection0, String s) {
    }

    public final boolean zza(ServiceConnection serviceConnection0) {
    }

    public final void zzb(ServiceConnection serviceConnection0, String s) {
    }

    public final void zze(String s) {
    }

    public final void zzf(String s) {
    }

    public final boolean zzr() {
    }
}

