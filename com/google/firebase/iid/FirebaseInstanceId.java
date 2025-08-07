package com.google.firebase.iid;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import com.google.android.gms.tasks.Task;
import com.google.firebase.DataCollectionDefaultChange;
import com.google.firebase.FirebaseApp;
import com.google.firebase.events.EventHandler;
import com.google.firebase.events.Subscriber;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.platforminfo.UserAgentPublisher;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

public class FirebaseInstanceId {
    final class zza {
        final FirebaseInstanceId zza;
        private boolean zzb;
        private final Subscriber zzc;
        private boolean zzd;
        private EventHandler zze;
        private Boolean zzf;

        zza(FirebaseInstanceId firebaseInstanceId0, Subscriber subscriber0) {
        }

        final void zza(boolean z) {
            synchronized(this) {
                this.zzb();
                if(this.zze != null) {
                    this.zzc.unsubscribe(DataCollectionDefaultChange.class, this.zze);
                    this.zze = null;
                }
                SharedPreferences.Editor sharedPreferences$Editor0 = FirebaseInstanceId.zza(this.zza).getApplicationContext().getSharedPreferences("com.google.firebase.messaging", 0).edit();
                sharedPreferences$Editor0.putBoolean("auto_init", z);
                sharedPreferences$Editor0.apply();
                if(z) {
                    FirebaseInstanceId.zzb(this.zza);
                }
                this.zzf = Boolean.valueOf(z);
            }
        }

        final boolean zza() {
        }

        private final void zzb() {
        }

        private final Boolean zzc() {
            Context context0 = FirebaseInstanceId.zza(this.zza).getApplicationContext();
            SharedPreferences sharedPreferences0 = context0.getSharedPreferences("com.google.firebase.messaging", 0);
            if(sharedPreferences0.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences0.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager0 = context0.getPackageManager();
                if(packageManager0 != null) {
                    ApplicationInfo applicationInfo0 = packageManager0.getApplicationInfo("com.dji.industry.pilot", 0x80);
                    if(applicationInfo0 != null && applicationInfo0.metaData != null && (applicationInfo0.metaData.containsKey("firebase_messaging_auto_init_enabled"))) {
                        return Boolean.valueOf(applicationInfo0.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
                    }
                }
            }
            catch(PackageManager.NameNotFoundException unused_ex) {
            }
            return null;
        }

        private final boolean zzd() {
        }
    }

    private static final long zza;
    private static zzaz zzb;
    private static ScheduledExecutorService zzc;
    private final Executor zzd;
    private final FirebaseApp zze;
    private final zzao zzf;
    private final zzt zzg;
    private final zzat zzh;
    private final FirebaseInstallationsApi zzi;
    private boolean zzj;
    private final zza zzk;

    static {
    }

    FirebaseInstanceId(FirebaseApp firebaseApp0, Subscriber subscriber0, UserAgentPublisher userAgentPublisher0, HeartBeatInfo heartBeatInfo0, FirebaseInstallationsApi firebaseInstallationsApi0) {
    }

    private FirebaseInstanceId(FirebaseApp firebaseApp0, zzao zzao0, Executor executor0, Executor executor1, Subscriber subscriber0, UserAgentPublisher userAgentPublisher0, HeartBeatInfo heartBeatInfo0, FirebaseInstallationsApi firebaseInstallationsApi0) {
    }

    public void deleteInstanceId() throws IOException {
    }

    public void deleteToken(String s, String s1) throws IOException {
    }

    public long getCreationTime() {
    }

    public String getId() {
    }

    public static FirebaseInstanceId getInstance() {
        return FirebaseInstanceId.getInstance(FirebaseApp.getInstance());
    }

    public static FirebaseInstanceId getInstance(FirebaseApp firebaseApp0) {
    }

    public Task getInstanceId() {
    }

    public String getToken() {
    }

    public String getToken(String s, String s1) throws IOException {
    }

    private final Task zza(String s, String s1) {
    }

    static FirebaseApp zza(FirebaseInstanceId firebaseInstanceId0) {
    }

    private final Object zza(Task task0) throws IOException {
    }

    private static String zza(String s) {
    }

    private static void zza(FirebaseApp firebaseApp0) {
    }

    static void zza(Runnable runnable0, long v) {
    }

    static final void zza(CountDownLatch countDownLatch0, Task task0) {
    }

    final Task zza(String s, String s1, Task task0) throws Exception {
    }

    final Task zza(String s, String s1, String s2) {
    }

    final Task zza(String s, String s1, String s2, String s3) throws Exception {
    }

    final FirebaseApp zza() {
    }

    final void zza(long v) {
        synchronized(this) {
            FirebaseInstanceId.zza(new zzbb(this, Math.min(Math.max(30L, v << 1), FirebaseInstanceId.zza)), v);
            this.zzj = true;
        }
    }

    final void zza(boolean z) {
        __monitor_enter(this);
        this.zzj = z;
        __monitor_exit(this);
    }

    final boolean zza(zzay zzay0) {
    }

    private final zzay zzb(String s, String s1) {
    }

    static void zzb(FirebaseInstanceId firebaseInstanceId0) {
        firebaseInstanceId0.zzj();
    }

    final zzay zzb() {
    }

    public final void zzb(boolean z) {
    }

    final String zzc() throws IOException {
    }

    static boolean zzd() {
    }

    final void zze() {
        synchronized(this) {
            FirebaseInstanceId.zzb.zza();
            if(this.zzk.zza()) {
                this.zzk();
            }
        }
    }

    public final boolean zzf() {
    }

    final void zzg() {
        FirebaseInstanceId.zzb.zzc(this.zzm());
        this.zzk();
    }

    public final boolean zzh() {
        return this.zzk.zza();
    }

    final void zzi() {
    }

    private final void zzj() {
    }

    private final void zzk() {
    }

    private final String zzl() {
    }

    private final String zzm() {
    }
}

