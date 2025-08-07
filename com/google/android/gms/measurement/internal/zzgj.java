package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class zzgj extends zzhk {
    private zzgn zza;
    private zzgn zzb;
    private final PriorityBlockingQueue zzc;
    private final BlockingQueue zzd;
    private final Thread.UncaughtExceptionHandler zze;
    private final Thread.UncaughtExceptionHandler zzf;
    private final Object zzg;
    private final Semaphore zzh;
    private volatile boolean zzi;
    private static final AtomicLong zzj;

    static {
        zzgj.zzj = new AtomicLong(0x8000000000000000L);
    }

    zzgj(zzgq zzgq0) {
    }

    static zzgn zza(zzgj zzgj0, zzgn zzgn0) {
    }

    static Semaphore zza(zzgj zzgj0) {
    }

    private final void zza(zzgo zzgo0) {
        Object object0 = this.zzg;
        synchronized(object0) {
            this.zzc.add(zzgo0);
            if(this.zza == null) {
                this.zza = new zzgn(this, "Measurement Worker", this.zzc);
                this.zza.setUncaughtExceptionHandler(this.zze);
                this.zza.start();
            }
            else {
                this.zza.zza();
            }
            return;
        }
    }

    final Object zza(AtomicReference atomicReference0, long v, String s, Runnable runnable0) {
    }

    public final Future zza(Callable callable0) throws IllegalStateException {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zza() {
    }

    public final void zza(Runnable runnable0) throws IllegalStateException {
        this.zzaa();
        Preconditions.checkNotNull(runnable0);
        this.zza(new zzgo(this, runnable0, false, "Task exception on worker thread"));
    }

    static zzgn zzb(zzgj zzgj0, zzgn zzgn0) {
    }

    static boolean zzb(zzgj zzgj0) {
    }

    public final Future zzb(Callable callable0) throws IllegalStateException {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzb() {
        super.zzb();
    }

    public final void zzb(Runnable runnable0) throws IllegalStateException {
    }

    static Object zzc(zzgj zzgj0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzc() {
    }

    static zzgn zzd(zzgj zzgj0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzd() {
    }

    static zzgn zze(zzgj zzgj0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhk
    protected final boolean zze() {
    }

    public final boolean zzg() {
    }

    static AtomicLong zzh() {
        return zzgj.zzj;
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzah zzl() {
        return super.zzl();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final Clock zzm() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final Context zzn() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfh zzo() {
        return super.zzo();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzla zzp() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzgj zzq() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfj zzr() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfv zzs() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzx zzt() {
        return super.zzt();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzw zzu() {
        return super.zzu();
    }
}

