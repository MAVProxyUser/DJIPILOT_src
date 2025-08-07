package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import com.google.android.gms.common.wrappers.Wrappers;
import java.lang.reflect.Method;
import java.util.List;

public class WorkSourceUtil {
    private static final int zzhj;
    private static final Method zzhk;
    private static final Method zzhl;
    private static final Method zzhm;
    private static final Method zzhn;
    private static final Method zzho;
    private static final Method zzhp;
    private static final Method zzhq;

    static {
        WorkSourceUtil.zzhj = Process.myUid();
        WorkSourceUtil.zzhk = WorkSourceUtil.zzx();
        WorkSourceUtil.zzhl = WorkSourceUtil.zzy();
        WorkSourceUtil.zzhm = WorkSourceUtil.zzz();
        WorkSourceUtil.zzhn = WorkSourceUtil.zzaa();
        WorkSourceUtil.zzho = WorkSourceUtil.zzab();
        WorkSourceUtil.zzhp = WorkSourceUtil.zzac();
        WorkSourceUtil.zzhq = WorkSourceUtil.zzad();
    }

    public static WorkSource fromPackage(Context context0, String s) {
        ApplicationInfo applicationInfo0;
        if(context0 != null && context0.getPackageManager() != null && s != null) {
            try {
                applicationInfo0 = Wrappers.packageManager(context0).getApplicationInfo(s, 0);
            }
            catch(PackageManager.NameNotFoundException unused_ex) {
                String s1 = String.valueOf(s);
                Log.e("WorkSourceUtil", (s1.length() == 0 ? new String("Could not find package: ") : "Could not find package: " + s1));
                return null;
            }
            if(applicationInfo0 == null) {
                String s2 = String.valueOf(s);
                Log.e("WorkSourceUtil", (s2.length() == 0 ? new String("Could not get applicationInfo from package: ") : "Could not get applicationInfo from package: " + s2));
                return null;
            }
            return WorkSourceUtil.zza(applicationInfo0.uid, s);
        }
        return null;
    }

    public static WorkSource fromPackageAndModuleExperimentalPi(Context context0, String s, String s1) {
    }

    public static List getNames(WorkSource workSource0) {
    }

    public static boolean hasWorkSourcePermission(Context context0) {
    }

    private static int zza(WorkSource workSource0) {
    }

    private static WorkSource zza(int v, String s) {
    }

    private static String zza(WorkSource workSource0, int v) {
    }

    private static void zza(WorkSource workSource0, int v, String s) {
    }

    private static Method zzaa() {
        return WorkSource.class.getMethod("get", Integer.TYPE);
    }

    private static Method zzab() {
        return WorkSource.class.getMethod("getName", Integer.TYPE);
    }

    private static final Method zzac() {
    }

    private static final Method zzad() {
    }

    private static int zzd(Context context0, String s) {
    }

    private static Method zzx() {
    }

    private static Method zzy() {
    }

    private static Method zzz() {
    }
}

