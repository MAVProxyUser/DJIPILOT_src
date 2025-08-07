package com.google.android.gms.common.util;

import android.content.Context;
import android.os.DropBoxManager;

public final class CrashUtils {
    private static final String[] zzgg;
    private static DropBoxManager zzgh;
    private static boolean zzgi;
    private static int zzgj;
    private static int zzgk;
    private static int zzgl;

    static {
        CrashUtils.zzgg = new String[]{"android.", "com.android.", "dalvik.", "java.", "javax."};
        CrashUtils.zzgh = null;
        CrashUtils.zzgi = false;
        CrashUtils.zzgj = -1;
        CrashUtils.zzgk = 0;
        CrashUtils.zzgl = 0;
    }

    public static boolean addDynamiteErrorToDropBox(Context context0, Throwable throwable0) {
    }

    private static boolean zza(Context context0, Throwable throwable0, int v) {
    }
}

