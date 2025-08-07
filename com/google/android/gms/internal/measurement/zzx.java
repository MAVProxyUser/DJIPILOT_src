package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzhp;
import com.google.android.gms.measurement.internal.zzhq;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;

public class zzx {
    abstract class zza implements Runnable {
        final long zza;
        final long zzb;
        private final boolean zzc;
        private final zzx zzd;

        zza(zzx zzx0) {
        }

        zza(zzx zzx0, boolean z) {
        }

        @Override
        public void run() {
        }

        abstract void zza() throws RemoteException;

        protected void zzb() {
        }
    }

    static final class zzb extends zzr {
        private final zzhp zza;

        zzb(zzhp zzhp0) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzs
        public final int zza() {
            return System.identityHashCode(this.zza);
        }

        @Override  // com.google.android.gms.internal.measurement.zzs
        public final void zza(String s, String s1, Bundle bundle0, long v) {
        }
    }

    static final class zzc extends zzr {
        private final zzhq zza;

        zzc(zzhq zzhq0) {
        }

        @Override  // com.google.android.gms.internal.measurement.zzs
        public final int zza() {
        }

        @Override  // com.google.android.gms.internal.measurement.zzs
        public final void zza(String s, String s1, Bundle bundle0, long v) {
        }
    }

    final class zzd implements Application.ActivityLifecycleCallbacks {
        final zzx zza;

        zzd(zzx zzx0) {
        }

        @Override  // android.app.Application$ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity0, Bundle bundle0) {
        }

        @Override  // android.app.Application$ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity0) {
        }

        @Override  // android.app.Application$ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity0) {
        }

        @Override  // android.app.Application$ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity0) {
        }

        @Override  // android.app.Application$ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity0, Bundle bundle0) {
            zzk zzk0 = new zzk();
            zzbi zzbi0 = new zzbi(this, activity0, zzk0);
            zzx.zza(this.zza, zzbi0);
            Bundle bundle1 = zzk0.zzb(50L);
            if(bundle1 != null) {
                bundle0.putAll(bundle1);
            }
        }

        @Override  // android.app.Application$ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity0) {
        }

        @Override  // android.app.Application$ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity0) {
        }
    }

    protected final Clock zza;
    private static volatile zzx zzb;
    private final String zzc;
    private final ExecutorService zzd;
    private final AppMeasurementSdk zze;
    private List zzf;
    private int zzg;
    private static Boolean zzh;
    private static Boolean zzi;
    private static boolean zzj;
    private static Boolean zzk;
    private static String zzl;
    private static String zzm;
    private static boolean zzn;
    private static boolean zzo;
    private boolean zzp;
    private String zzq;
    private zzm zzr;

    static {
    }

    private zzx(Context context0, String s, String s1, String s2, Bundle bundle0) {
    }

    static zzm zza(zzx zzx0, zzm zzm0) {
    }

    public static zzx zza(Context context0) {
    }

    public static zzx zza(Context context0, String s, String s1, String s2, Bundle bundle0) {
    }

    static List zza(zzx zzx0, List list0) {
    }

    private final void zza(zza zzx$zza0) {
        this.zzd.execute(zzx$zza0);
    }

    static void zza(zzx zzx0, zza zzx$zza0) {
    }

    static void zza(zzx zzx0, Exception exception0, boolean z, boolean z1) {
    }

    private final void zza(Exception exception0, boolean z, boolean z1) {
    }

    private final void zza(String s, String s1, Bundle bundle0, boolean z, boolean z1, Long long0) {
    }

    private final void zza(String s, String s1, Object object0, boolean z) {
        this.zza(new zzaz(this, s, s1, object0, z));
    }

    private static boolean zza(Context context0, String s) {
    }

    static boolean zza(zzx zzx0) {
    }

    static boolean zza(zzx zzx0, String s, String s1) {
    }

    public final Bundle zza(Bundle bundle0, boolean z) {
    }

    protected final zzm zza(Context context0, boolean z) {
    }

    public final AppMeasurementSdk zza() {
        return this.zze;
    }

    public final Object zza(int v) {
    }

    public final Map zza(String s, String s1, boolean z) {
        zzk zzk0 = new zzk();
        this.zza(new zzap(this, s, s1, z, zzk0));
        Bundle bundle0 = zzk0.zzb(5000L);
        if(bundle0 != null && bundle0.size() != 0) {
            Map map0 = new HashMap(bundle0.size());
            for(Object object0: bundle0.keySet()) {
                String s2 = (String)object0;
                Object object1 = bundle0.get(s2);
                if(!(object1 instanceof Double) && !(object1 instanceof Long) && !(object1 instanceof String)) {
                    continue;
                }
                map0.put(s2, object1);
            }
            return map0;
        }
        return Collections.emptyMap();
    }

    public final void zza(int v, String s, Object object0, Object object1, Object object2) {
    }

    public final void zza(long v) {
    }

    public final void zza(Activity activity0, String s, String s1) {
    }

    public final void zza(Bundle bundle0) {
        this.zza(new zzbb(this, bundle0));
    }

    public final void zza(zzhp zzhp0) {
        Preconditions.checkNotNull(zzhp0);
        this.zza(new zzaw(this, zzhp0));
    }

    public final void zza(zzhq zzhq0) {
        this.zza(new zzaj(this, zzhq0));
    }

    public final void zza(String s) {
    }

    public final void zza(String s, Bundle bundle0) {
    }

    public final void zza(String s, String s1) {
    }

    public final void zza(String s, String s1, Bundle bundle0) {
        this.zza(s, s1, bundle0, true, true, null);
    }

    public final void zza(String s, String s1, Bundle bundle0, long v) {
        this.zza(s, s1, bundle0, true, false, Long.valueOf(v));
    }

    public final void zza(String s, String s1, Object object0) {
        this.zza(s, s1, object0, true);
    }

    public final void zza(boolean z) {
    }

    static String zzb(zzx zzx0) {
    }

    public static boolean zzb(Context context0) {
    }

    public final List zzb(String s, String s1) {
    }

    public final void zzb() {
    }

    public final void zzb(long v) {
    }

    public final void zzb(zzhp zzhp0) {
    }

    public final void zzb(String s) {
    }

    public final void zzb(String s, String s1, Bundle bundle0) {
    }

    public final void zzb(boolean z) {
    }

    static void zzc(Context context0) {
    }

    private static boolean zzc(String s, String s1) {
    }

    public final String zzc() {
    }

    public final void zzc(String s) {
        this.zza(new zzak(this, s));
    }

    static int zzd(Context context0) {
    }

    static List zzd(zzx zzx0) {
    }

    public final int zzd(String s) {
    }

    public final String zzd() {
    }

    static int zze(Context context0) {
    }

    public final long zze() {
        zzk zzk0 = new zzk();
        this.zza(new zzao(this, zzk0));
        Long long0 = (Long)zzk.zza(zzk0.zzb(500L), Long.class);
        if(long0 == null) {
            int v = this.zzg + 1;
            this.zzg = v;
            return new Random(System.nanoTime() ^ this.zza.currentTimeMillis()).nextLong() + ((long)v);
        }
        return (long)long0;
    }

    private static boolean zzf(Context context0) {
    }

    public final String zzf() {
    }

    private static int zzg(Context context0) {
    }

    public final String zzg() {
    }

    private static int zzh(Context context0) {
    }

    public final String zzh() {
    }

    private static void zzi(Context context0) {
    }

    public final String zzi() {
    }

    static Boolean zzj() {
    }

    private static boolean zzk() {
    }
}

