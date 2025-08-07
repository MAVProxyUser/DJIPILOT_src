package com.amap.api.services.a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.text.TextUtils;

public class bg {
    static String a;
    static boolean b;
    private static String c;
    private static String d;
    private static String e;
    private static String f;

    static {
    }

    public static String a(Context context0) {
        try {
            return bg.h(context0);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return "";
        }
    }

    static void a(String s) {
    }

    static boolean a() {
    }

    public static String b(Context context0) {
    }

    private static boolean b(String s) {
        if(!TextUtils.isEmpty(s)) {
            char[] arr_c = s.toCharArray();
            int v = 0;
            while(v < arr_c.length) {
                int v1 = arr_c[v];
                if(65 <= v1 && v1 <= 0x7A || 0x30 <= v1 && v1 <= 58 || v1 == 46) {
                    ++v;
                    continue;
                }
                try {
                    cf.b(bq.a(), s, "errorPackage");
                }
                catch(Throwable unused_ex) {
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static String c(Context context0) {
    }

    public static String d(Context context0) {
        try {
            if(!"".equals(bg.e)) {
                return bg.e;
            }
            bg.e = context0.getPackageManager().getPackageInfo("com.dji.industry.pilot", 0).versionName;
        }
        catch(Throwable throwable0) {
            cc.a(throwable0, "AI", "gAV");
        }
        return bg.e == null ? "" : bg.e;
    }

    public static String e(Context context0) {
    }

    public static String f(Context context0) {
    }

    private static String g(Context context0) {
    }

    private static String h(Context context0) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo0 = context0.getPackageManager().getApplicationInfo("com.dji.industry.pilot", 0x80);
        if(applicationInfo0 != null && applicationInfo0.metaData != null) {
            bg.f = applicationInfo0.metaData.getString("com.amap.api.v2.apikey");
            return "";
        }
        return "";
    }
}

