package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import com.google.android.gms.measurement.internal.zzjx;
import com.google.android.gms.measurement.internal.zzkb;

public final class AppMeasurementService extends Service implements zzkb {
    private zzjx zza;

    @Override  // android.app.Service
    public final IBinder onBind(Intent intent0) {
    }

    @Override  // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.zza().zza();
    }

    @Override  // android.app.Service
    public final void onDestroy() {
    }

    @Override  // android.app.Service
    public final void onRebind(Intent intent0) {
    }

    @Override  // android.app.Service
    public final int onStartCommand(Intent intent0, int v, int v1) {
        return this.zza().zza(intent0, v, v1);
    }

    @Override  // android.app.Service
    public final boolean onUnbind(Intent intent0) {
    }

    private final zzjx zza() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzkb
    public final void zza(JobParameters jobParameters0, boolean z) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzkb
    public final void zza(Intent intent0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzkb
    public final boolean zza(int v) {
    }
}

