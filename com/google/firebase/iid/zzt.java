package com.google.firebase.iid;

import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseApp;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.platforminfo.UserAgentPublisher;
import java.io.IOException;
import java.util.concurrent.Executor;

public final class zzt {
    private final FirebaseApp zza;
    private final zzao zzb;
    private final zzau zzc;
    private final Executor zzd;
    private final UserAgentPublisher zze;
    private final HeartBeatInfo zzf;
    private final FirebaseInstallationsApi zzg;

    private zzt(FirebaseApp firebaseApp0, zzao zzao0, Executor executor0, zzau zzau0, UserAgentPublisher userAgentPublisher0, HeartBeatInfo heartBeatInfo0, FirebaseInstallationsApi firebaseInstallationsApi0) {
    }

    public zzt(FirebaseApp firebaseApp0, zzao zzao0, Executor executor0, UserAgentPublisher userAgentPublisher0, HeartBeatInfo heartBeatInfo0, FirebaseInstallationsApi firebaseInstallationsApi0) {
    }

    private static Task zza(Task task0) {
    }

    private final Task zza(String s, String s1, String s2, Bundle bundle0) {
    }

    private final String zza() {
    }

    public final Task zza(String s, String s1, String s2) {
    }

    final void zza(String s, String s1, String s2, Bundle bundle0, TaskCompletionSource taskCompletionSource0) {
        try {
            this.zzb(s, s1, s2, bundle0);
            taskCompletionSource0.setResult(this.zzc.zza(bundle0));
        }
        catch(IOException iOException0) {
            taskCompletionSource0.setException(iOException0);
        }
    }

    private final Bundle zzb(String s, String s1, String s2, Bundle bundle0) {
    }

    private final Task zzb(Task task0) {
    }

    public final Task zzb(String s, String s1, String s2) {
    }

    public final Task zzc(String s, String s1, String s2) {
    }

    public final Task zzd(String s, String s1, String s2) {
    }
}

