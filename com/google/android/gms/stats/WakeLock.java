package com.google.android.gms.stats;

import android.content.Context;
import android.os.PowerManager.WakeLock;
import android.os.WorkSource;
import com.google.android.gms.common.util.WorkSourceUtil;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

public class WakeLock {
    public interface zza {
    }

    private final Object zza;
    private final PowerManager.WakeLock zzb;
    private WorkSource zzc;
    private final int zzd;
    private final String zze;
    private final String zzf;
    private final String zzg;
    private final Context zzh;
    private boolean zzi;
    private final Map zzj;
    private final Set zzk;
    private int zzl;
    private AtomicInteger zzm;
    private static ScheduledExecutorService zzn;
    private static volatile zza zzo;

    static {
    }

    public WakeLock(Context context0, int v, String s) {
    }

    private WakeLock(Context context0, int v, String s, String s1, String s2) {
    }

    private WakeLock(Context context0, int v, String s, String s1, String s2, String s3) {
    }

    public void acquire(long v) {
    }

    public boolean isHeld() {
    }

    public void release() {
    }

    public void setReferenceCounted(boolean z) {
        this.zzb.setReferenceCounted(z);
        this.zzi = z;
    }

    private final String zza(String s) {
    }

    private final List zza() {
        return WorkSourceUtil.getNames(this.zzc);
    }

    private final void zza(int v) {
    }

    static void zza(WakeLock wakeLock0, int v) {
    }
}

