package com.google.firebase.iid;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.google.firebase.FirebaseApp;

public final class zzao {
    private final Context zza;
    private String zzb;
    private String zzc;
    private int zzd;
    private int zze;

    public zzao(Context context0) {
    }

    private final PackageInfo zza(String s) {
    }

    public static String zza(FirebaseApp firebaseApp0) {
    }

    public final boolean zza() {
    }

    public final int zzb() {
    }

    public final String zzc() {
        String s;
        synchronized(this) {
            if(this.zzb == null) {
                this.zzf();
            }
            s = this.zzb;
        }
        return s;
    }

    public final String zzd() {
    }

    public final int zze() {
        int v;
        synchronized(this) {
            if(this.zzd == 0) {
                PackageInfo packageInfo0 = this.zza("com.google.android.gms");
                if(packageInfo0 != null) {
                    this.zzd = packageInfo0.versionCode;
                }
            }
            v = this.zzd;
        }
        return v;
    }

    private final void zzf() {
    }
}

