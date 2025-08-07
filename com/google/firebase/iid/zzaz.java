package com.google.firebase.iid;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import java.util.Map;

final class zzaz {
    private final SharedPreferences zza;
    private final Context zzb;
    private final Map zzc;

    public zzaz(Context context0) {
    }

    private static String zza(String s, String s1) {
    }

    public final long zza(String s) {
    }

    public final zzay zza(String s, String s1, String s2) {
    }

    public final void zza() {
    }

    public final void zza(String s, String s1, String s2, String s3, String s4) {
        String s5;
        synchronized(this) {
            s5 = zzay.zza(s3, s4, System.currentTimeMillis());
            if(s5 == null) {
                return;
            }
            goto label_5;
        }
        return;
        try {
        label_5:
            SharedPreferences.Editor sharedPreferences$Editor0 = this.zza.edit();
            sharedPreferences$Editor0.putString(zzaz.zzc(s, s1, s2), s5);
            sharedPreferences$Editor0.commit();
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    private final boolean zzb() {
        boolean z;
        synchronized(this) {
            z = this.zza.getAll().isEmpty();
        }
        return z;
    }

    public final long zzb(String s) {
    }

    public final void zzb(String s, String s1, String s2) {
    }

    private static String zzc(String s, String s1, String s2) {
        return s + "|T|" + s1 + "|" + s2;
    }

    public final void zzc(String s) {
    }

    private final long zzd(String s) {
    }
}

