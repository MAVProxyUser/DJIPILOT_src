package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import java.util.List;
import java.util.Map;

public final class zzbx implements zzcb {
    private static final Map zza;
    private final ContentResolver zzb;
    private final Uri zzc;
    private final ContentObserver zzd;
    private final Object zze;
    private volatile Map zzf;
    private final List zzg;
    private static final String[] zzh;

    static {
    }

    private zzbx(ContentResolver contentResolver0, Uri uri0) {
    }

    public static zzbx zza(ContentResolver contentResolver0, Uri uri0) {
        zzbx zzbx1;
        Class class0 = zzbx.class;
        synchronized(class0) {
            zzbx zzbx0 = (zzbx)zzbx.zza.get(uri0);
            if(zzbx0 == null) {
                try {
                    zzbx1 = new zzbx(contentResolver0, uri0);
                }
                catch(SecurityException unused_ex) {
                    return zzbx0;
                }
                try {
                    zzbx.zza.put(uri0, zzbx1);
                }
                catch(SecurityException unused_ex) {
                }
                zzbx0 = zzbx1;
            }
            return zzbx0;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.zzcb
    public final Object zza(String s) {
    }

    public final Map zza() {
    }

    public final void zzb() {
    }

    static void zzc() {
    }

    final Map zzd() {
    }

    private final Map zze() {
    }
}

