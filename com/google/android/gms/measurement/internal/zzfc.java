package com.google.android.gms.measurement.internal;

import java.util.Iterator;

public final class zzfc {
    private final String zza;
    private final zzfa zzb;
    private final Object zzc;
    private final Object zzd;
    private final Object zze;
    private static final Object zzf;
    private volatile Object zzg;
    private volatile Object zzh;

    static {
        zzfc.zzf = new Object();
    }

    private zzfc(String s, Object object0, Object object1, zzfa zzfa0) {
    }

    zzfc(String s, Object object0, Object object1, zzfa zzfa0, zzex zzex0) {
    }

    public final Object zza(Object object0) {
        Object object6;
        Object object5;
        zzfc zzfc0;
        Object object1 = this.zze;
        synchronized(object1) {
        }
        if(object0 != null) {
            return object0;
        }
        if(zzez.zza == null) {
            return this.zzc;
        }
        Object object2 = zzfc.zzf;
        synchronized(object2) {
            if(zzw.zza()) {
                Object object3 = this.zzh == null ? this.zzc : this.zzh;
                return object3;
            }
        }
        try {
            Iterator iterator0 = zzap.zzdh().iterator();
            while(true) {
            label_23:
                if(!iterator0.hasNext()) {
                    goto label_40;
                }
                Object object4 = iterator0.next();
                zzfc0 = (zzfc)object4;
                boolean z = zzw.zza();
                if(z) {
                    throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                }
                object5 = null;
                try {
                    if(zzfc0.zzb != null) {
                        object5 = zzfc0.zzb.zza();
                    }
                }
                catch(IllegalStateException unused_ex) {
                }
                object6 = zzfc.zzf;
                __monitor_enter(object6);
                break;
            }
        }
        catch(SecurityException unused_ex) {
            goto label_40;
        }
        try {
            zzfc0.zzh = object5;
            __monitor_exit(object6);
            goto label_23;
        label_37:
            __monitor_exit(object6);
        }
        catch(Throwable throwable2) {
            goto label_37;
        }
        try {
            throw throwable2;
        }
        catch(SecurityException unused_ex) {
        label_40:
            zzfa zzfa0 = this.zzb;
            if(zzfa0 == null) {
                return this.zzc;
            }
            try {
                return zzfa0.zza();
            }
            catch(SecurityException unused_ex) {
            }
            catch(IllegalStateException unused_ex) {
                return this.zzc;
            }
            return this.zzc;
        }
    }

    public final String zza() {
        return this.zza;
    }
}

