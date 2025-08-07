package com.google.android.gms.common.config;

import android.content.Context;
import android.os.Binder;
import android.os.StrictMode.ThreadPolicy;
import android.os.StrictMode;
import java.util.HashSet;

public abstract class GservicesValue {
    interface zza {
        Long getLong(String arg1, Long arg2);

        String getString(String arg1, String arg2);

        Boolean zza(String arg1, Boolean arg2);

        Float zza(String arg1, Float arg2);

        Integer zza(String arg1, Integer arg2);
    }

    protected final String mKey;
    private static final Object sLock;
    private static zza zzbm;
    private static int zzbn;
    private static Context zzbo;
    private static HashSet zzbp;
    protected final Object zzbq;
    private Object zzbr;

    static {
    }

    protected GservicesValue(String s, Object object0) {
    }

    public final Object get() {
        Object object4;
        long v;
        Object object3;
        Object object0 = this.zzbr;
        if(object0 != null) {
            return object0;
        }
        StrictMode.ThreadPolicy strictMode$ThreadPolicy0 = StrictMode.allowThreadDiskReads();
        Object object1 = GservicesValue.sLock;
        synchronized(object1) {
        }
        Object object2 = GservicesValue.sLock;
        synchronized(object2) {
            GservicesValue.zzbp = null;
            GservicesValue.zzbo = null;
        }
        try {
            try {
                object3 = this.zzd(this.mKey);
                goto label_34;
            }
            catch(SecurityException unused_ex) {
            }
            v = Binder.clearCallingIdentity();
        }
        catch(Throwable throwable2) {
            StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
            throw throwable2;
        }
        try {
            object4 = this.zzd(this.mKey);
            goto label_28;
        }
        catch(Throwable throwable3) {
            try {
                Binder.restoreCallingIdentity(v);
                throw throwable3;
            label_28:
                Binder.restoreCallingIdentity(v);
            }
            catch(Throwable throwable2) {
                StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
                throw throwable2;
            }
        }
        StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
        return object4;
    label_34:
        StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
        return object3;
    }

    public final Object getBinderSafe() {
    }

    public static boolean isInitialized() {
    }

    public void override(Object object0) {
    }

    public void resetOverride() {
    }

    public static GservicesValue value(String s, Float float0) {
    }

    public static GservicesValue value(String s, Integer integer0) {
    }

    public static GservicesValue value(String s, Long long0) {
    }

    public static GservicesValue value(String s, String s1) {
    }

    public static GservicesValue value(String s, boolean z) {
        return new com.google.android.gms.common.config.zza(s, Boolean.valueOf(z));
    }

    protected abstract Object zzd(String arg1);

    private static boolean zzi() {
    }
}

