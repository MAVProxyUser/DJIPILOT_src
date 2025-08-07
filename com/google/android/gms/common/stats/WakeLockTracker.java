package com.google.android.gms.common.stats;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.common.util.zza;
import java.util.List;

public class WakeLockTracker {
    private static WakeLockTracker zzgc;
    private static Boolean zzgd;
    private static boolean zzge;

    static {
    }

    public static WakeLockTracker getInstance() {
    }

    public void registerAcquireEvent(Context context0, Intent intent0, String s, String s1, String s2, int v, String s3) {
    }

    public void registerDeadlineEvent(Context context0, String s, String s1, String s2, int v, List list0, boolean z, long v1) {
        if(!WakeLockTracker.zzw()) {
            return;
        }
        WakeLockTracker.zza(context0, new WakeLockEvent(System.currentTimeMillis(), 16, s, v, StatsUtils.zza(list0), null, v1, zza.zzg(context0), s1, "com.dji.industry.pilot", zza.zzh(context0), 0L, s2, z));
    }

    public void registerEvent(Context context0, String s, int v, String s1, String s2, String s3, int v1, List list0) {
    }

    public void registerEvent(Context context0, String s, int v, String s1, String s2, String s3, int v1, List list0, long v2) {
    }

    public void registerReleaseEvent(Context context0, Intent intent0) {
    }

    private static void zza(Context context0, WakeLockEvent wakeLockEvent0) {
        try {
            context0.startService(new Intent().setComponent(LoggingConstants.zzfg).putExtra("com.google.android.gms.common.stats.EXTRA_LOG_EVENT", wakeLockEvent0));
        }
        catch(Exception exception0) {
            Log.wtf("WakeLockTracker", exception0);
        }
    }

    private static boolean zzw() {
    }
}

