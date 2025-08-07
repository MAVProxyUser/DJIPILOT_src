package com.google.android.gms.common.wrappers;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Binder;
import android.os.Process;

public class PackageManagerWrapper {
    private final Context zzhx;

    public PackageManagerWrapper(Context context0) {
    }

    public int checkCallingOrSelfPermission(String s) {
    }

    public int checkPermission(String s, String s1) {
    }

    public ApplicationInfo getApplicationInfo(String s, int v) throws PackageManager.NameNotFoundException {
    }

    public CharSequence getApplicationLabel(String s) throws PackageManager.NameNotFoundException {
    }

    public PackageInfo getPackageInfo(String s, int v) throws PackageManager.NameNotFoundException {
        return this.zzhx.getPackageManager().getPackageInfo(s, v);
    }

    public final String[] getPackagesForUid(int v) {
        return this.zzhx.getPackageManager().getPackagesForUid(v);
    }

    public boolean isCallerInstantApp() {
        if(Binder.getCallingUid() == Process.myUid()) {
            return InstantApps.isInstantApp(this.zzhx);
        }
        String s = this.zzhx.getPackageManager().getNameForUid(Binder.getCallingUid());
        return s == null ? false : this.zzhx.getPackageManager().isInstantApp(s);
    }

    public final PackageInfo zza(String s, int v, int v1) throws PackageManager.NameNotFoundException {
    }

    public final boolean zzb(int v, String s) {
    }
}

