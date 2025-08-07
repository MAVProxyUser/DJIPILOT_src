package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks;
import com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener;
import com.google.android.gms.common.internal.Preconditions;

public final class zzjr implements ServiceConnection, BaseConnectionCallbacks, BaseOnConnectionFailedListener {
    final zziz zza;
    private volatile boolean zzb;
    private volatile zzfk zzc;

    protected zzjr(zziz zziz0) {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient$BaseConnectionCallbacks
    public final void onConnected(Bundle bundle0) {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient$BaseOnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult0) {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient$BaseConnectionCallbacks
    public final void onConnectionSuspended(int v) {
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName0) {
        Preconditions.checkMainThread("MeasurementServiceConnection.onServiceDisconnected");
        this.zza.zzr().zzw().zza("Service disconnected");
        this.zza.zzq().zza(new zzjt(this, componentName0));
    }

    static boolean zza(zzjr zzjr0, boolean z) {
    }

    public final void zza() {
        if(this.zzc != null && ((this.zzc.isConnected()) || (this.zzc.isConnecting()))) {
            this.zzc.disconnect();
        }
        this.zzc = null;
    }

    public final void zza(Intent intent0) {
    }

    public final void zzb() {
    }
}

