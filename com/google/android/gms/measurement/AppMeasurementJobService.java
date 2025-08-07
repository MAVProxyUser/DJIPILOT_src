package com.google.android.gms.measurement;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import com.google.android.gms.measurement.internal.zzjx;
import com.google.android.gms.measurement.internal.zzkb;

public final class AppMeasurementJobService extends JobService implements zzkb {
    private zzjx zza;

    @Override  // android.app.Service
    public final void onCreate() {
    }

    @Override  // android.app.Service
    public final void onDestroy() {
    }

    @Override  // android.app.Service
    public final void onRebind(Intent intent0) {
        this.zza().zzc(intent0);
    }

    @Override  // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters0) {
    }

    @Override  // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters0) {
        return false;
    }

    @Override  // android.app.Service
    public final boolean onUnbind(Intent intent0) {
        return this.zza().zzb(intent0);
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
        throw new UnsupportedOperationException();
    }
}

