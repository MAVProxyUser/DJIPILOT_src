package com.google.firebase.iid;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import androidx.collection.SimpleArrayMap;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;

final class zzau {
    private static int zza;
    private static PendingIntent zzb;
    private final SimpleArrayMap zzc;
    private final Context zzd;
    private final zzao zze;
    private Messenger zzf;
    private Messenger zzg;
    private zzj zzh;

    static {
    }

    public zzau(Context context0, zzao zzao0) {
    }

    private static String zza() {
    }

    private static void zza(Context context0, Intent intent0) {
    }

    private final void zza(Message message0) {
    }

    static void zza(zzau zzau0, Message message0) {
    }

    private final void zza(String s, Bundle bundle0) {
        SimpleArrayMap simpleArrayMap0 = this.zzc;
        synchronized(simpleArrayMap0) {
            TaskCompletionSource taskCompletionSource0 = (TaskCompletionSource)this.zzc.remove(s);
            if(taskCompletionSource0 == null) {
                String s1 = String.valueOf(s);
                Log.w("FirebaseInstanceId", (s1.length() == 0 ? new String("Missing callback for ") : "Missing callback for " + s1));
                return;
            }
            taskCompletionSource0.setResult(bundle0);
            return;
        }
    }

    final Bundle zza(Bundle bundle0) throws IOException {
    }

    private final Bundle zzb(Bundle bundle0) throws IOException {
    }

    private final Bundle zzc(Bundle bundle0) throws IOException {
    }
}

