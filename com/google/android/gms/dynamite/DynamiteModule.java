package com.google.android.gms.dynamite;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;

public final class DynamiteModule {
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;

    }

    public static class LoadingException extends Exception {
        private LoadingException(String s) {
        }

        LoadingException(String s, zza zza0) {
            this(s);
        }

        private LoadingException(String s, Throwable throwable0) {
        }

        LoadingException(String s, Throwable throwable0, zza zza0) {
        }
    }

    public interface VersionPolicy {
        public interface com.google.android.gms.dynamite.DynamiteModule.VersionPolicy.zza {
            int getLocalVersion(Context arg1, String arg2);

            int zza(Context arg1, String arg2, boolean arg3) throws LoadingException;
        }

        public static final class zzb {
            public int zzir;
            public int zzis;
            public int zzit;

        }

        zzb zza(Context arg1, String arg2, com.google.android.gms.dynamite.DynamiteModule.VersionPolicy.zza arg3) throws LoadingException;
    }

    static final class com.google.android.gms.dynamite.DynamiteModule.zza {
        public Cursor zzio;

        private com.google.android.gms.dynamite.DynamiteModule.zza() {
        }

        com.google.android.gms.dynamite.DynamiteModule.zza(zza zza0) {
        }
    }

    static final class com.google.android.gms.dynamite.DynamiteModule.zzb implements com.google.android.gms.dynamite.DynamiteModule.VersionPolicy.zza {
        private final int zzip;
        private final int zziq;

        public com.google.android.gms.dynamite.DynamiteModule.zzb(int v, int v1) {
        }

        @Override  // com.google.android.gms.dynamite.DynamiteModule$VersionPolicy$zza
        public final int getLocalVersion(Context context0, String s) {
        }

        @Override  // com.google.android.gms.dynamite.DynamiteModule$VersionPolicy$zza
        public final int zza(Context context0, String s, boolean z) {
        }
    }

    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION;
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING;
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION;
    public static final VersionPolicy PREFER_LOCAL;
    public static final VersionPolicy PREFER_REMOTE;
    private static Boolean zzif;
    private static zzi zzig;
    private static zzk zzih;
    private static String zzii;
    private static int zzij;
    private static final ThreadLocal zzik;
    private static final com.google.android.gms.dynamite.DynamiteModule.VersionPolicy.zza zzil;
    private static final VersionPolicy zzim;
    private final Context zzin;

    static {
        DynamiteModule.zzik = new ThreadLocal();
        DynamiteModule.zzil = new zza();
        DynamiteModule.PREFER_REMOTE = new com.google.android.gms.dynamite.zzb();
        DynamiteModule.PREFER_LOCAL = new zzc();
        DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION = new zzd();
        DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new zze();
        DynamiteModule.PREFER_HIGHEST_OR_REMOTE_VERSION = new zzf();
        DynamiteModule.zzim = new zzg();
    }

    private DynamiteModule(Context context0) {
    }

    public static int getLocalVersion(Context context0, String s) {
    }

    public final Context getModuleContext() {
    }

    public static int getRemoteVersion(Context context0, String s) {
        return DynamiteModule.zza(context0, s, false);
    }

    public final IBinder instantiate(String s) throws LoadingException {
    }

    public static DynamiteModule load(Context context0, VersionPolicy dynamiteModule$VersionPolicy0, String s) throws LoadingException {
    }

    public static int zza(Context context0, String s, boolean z) {
    }

    private static DynamiteModule zza(Context context0, String s, int v) throws LoadingException {
    }

    private static void zza(ClassLoader classLoader0) throws LoadingException {
        zzk zzk0;
        try {
            IBinder iBinder0 = (IBinder)classLoader0.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor().newInstance();
            if(iBinder0 == null) {
                zzk0 = null;
            }
            else {
                IInterface iInterface0 = iBinder0.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                zzk0 = (iInterface0 instanceof zzk) ? ((zzk)iInterface0) : new zzl(iBinder0);
            }
            DynamiteModule.zzih = zzk0;
            return;
        }
        catch(NoSuchMethodException | InvocationTargetException | InstantiationException | IllegalAccessException | ClassNotFoundException classNotFoundException0) {
            throw new LoadingException("Failed to instantiate dynamite loader", classNotFoundException0, null);
        }
    }

    private static Boolean zzaj() {
    }

    private static int zzb(Context context0, String s, boolean z) {
    }

    private static DynamiteModule zzb(Context context0, String s, int v) throws LoadingException, RemoteException {
    }

    private static int zzc(Context context0, String s, boolean z) throws LoadingException {
        Class class0;
        int v;
        Cursor cursor2;
        Cursor cursor1;
        Cursor cursor0 = null;
        try {
            cursor1 = context0.getContentResolver().query(Uri.parse(("content://com.google.android.gms.chimera/" + (z ? "api_force_staging" : "api") + "/" + s)), null, null, null, null);
        }
        catch(Exception exception0) {
            cursor2 = null;
            goto label_41;
        }
        catch(Throwable throwable0) {
            goto label_46;
        }
        if(cursor1 != null) {
            try {
                if(!cursor1.moveToFirst()) {
                    goto label_31;
                }
                v = cursor1.getInt(0);
                if(v > 0) {
                    class0 = DynamiteModule.class;
                    __monitor_enter(class0);
                    goto label_14;
                }
                goto label_28;
            }
            catch(Exception exception1) {
                goto label_38;
            }
            catch(Throwable throwable1) {
                cursor0 = cursor1;
                throwable0 = throwable1;
                goto label_46;
            }
            try {
            label_14:
                DynamiteModule.zzii = cursor1.getString(2);
                int v1 = cursor1.getColumnIndex("loaderVersion");
                if(v1 >= 0) {
                    DynamiteModule.zzij = cursor1.getInt(v1);
                }
                __monitor_exit(class0);
                goto label_23;
            label_21:
                __monitor_exit(class0);
            }
            catch(Throwable throwable2) {
                goto label_21;
            }
            try {
                throw throwable2;
            label_23:
                com.google.android.gms.dynamite.DynamiteModule.zza dynamiteModule$zza0 = (com.google.android.gms.dynamite.DynamiteModule.zza)DynamiteModule.zzik.get();
                if(dynamiteModule$zza0 != null && dynamiteModule$zza0.zzio == null) {
                    dynamiteModule$zza0.zzio = cursor1;
                    goto label_26;
                }
                goto label_28;
            }
            catch(Exception exception1) {
                goto label_38;
            }
            catch(Throwable throwable1) {
                cursor0 = cursor1;
                throwable0 = throwable1;
                goto label_46;
            }
        label_26:
            cursor1 = null;
        label_28:
            if(cursor1 != null) {
                cursor1.close();
            }
            return v;
        }
        try {
        label_31:
            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
            throw new LoadingException("Failed to connect to dynamite module ContentResolver.", null);
        }
        catch(Exception exception1) {
            goto label_38;
        }
        catch(Throwable throwable1) {
        }
        cursor0 = cursor1;
        throwable0 = throwable1;
        goto label_46;
    label_38:
        cursor2 = cursor1;
        exception0 = exception1;
        try {
        label_41:
            if((exception0 instanceof LoadingException)) {
                throw exception0;
            }
            throw new LoadingException("V2 version check failed", exception0, null);
        }
        catch(Throwable throwable0) {
        }
        cursor0 = cursor2;
    label_46:
        if(cursor0 != null) {
            cursor0.close();
        }
        throw throwable0;
    }

    private static DynamiteModule zze(Context context0, String s) {
    }

    private static zzi zzj(Context context0) {
    }
}

