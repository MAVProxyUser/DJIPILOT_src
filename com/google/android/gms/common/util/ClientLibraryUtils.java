package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import com.google.android.gms.common.wrappers.Wrappers;

public class ClientLibraryUtils {
    public static int getClientVersion(Context context0, String s) {
    }

    public static boolean isPackageSide() {
    }

    private static PackageInfo zzb(Context context0, String s) {
    }

    public static boolean zzc(Context context0, String s) {
        "com.google.android.gms".equals(s);
        try {
            return (Wrappers.packageManager(context0).getApplicationInfo(s, 0).flags & 0x200000) != 0;
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            return false;
        }
    }
}

