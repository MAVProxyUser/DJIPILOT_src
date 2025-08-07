package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.util.Log;

public final class zzcj {
    private static volatile zzcy zza;
    private static final Object zzb;

    static {
        zzcj.zza = zzcy.zzc();
        zzcj.zzb = new Object();
    }

    private static boolean zza(Context context0) {
        PackageManager packageManager0 = context0.getPackageManager();
        try {
            return (packageManager0.getApplicationInfo("com.google.android.gms", 0).flags & 0x81) != 0;
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            return false;
        }
    }

    public static boolean zza(Context context0, Uri uri0) {
        String s = uri0.getAuthority();
        boolean z = false;
        if(!"com.google.android.gms.phenotype".equals(s)) {
            Log.e("PhenotypeClientHelper", s + " is an unsupported authority. Only com.google.android.gms.phenotype authority is supported.");
            return false;
        }
        if(zzcj.zza.zza()) {
            return ((Boolean)zzcj.zza.zzb()).booleanValue();
        }
        Object object0 = zzcj.zzb;
        synchronized(object0) {
            if(zzcj.zza.zza()) {
                return ((Boolean)zzcj.zza.zzb()).booleanValue();
            }
            ProviderInfo providerInfo0 = context0.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", 0);
            if(providerInfo0 != null && ("com.google.android.gms".equals(providerInfo0.packageName)) && (zzcj.zza(context0))) {
                z = true;
            }
            zzcj.zza = zzcy.zza(Boolean.valueOf(z));
        }
        return ((Boolean)zzcj.zza.zzb()).booleanValue();
    }
}

