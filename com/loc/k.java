package com.loc;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.text.TextUtils;

public final class k {
    static String a;
    static boolean b;
    private static String c;
    private static String d;
    private static String e;
    private static String f;

    static {
    }

    public static String a(Context context0) {
    }

    static void a(Context context0, String s) {
    }

    public static void a(String s) {
    }

    static boolean a() {
    }

    public static String b(Context context0) {
    }

    private static boolean b(String s) {
        if(!TextUtils.isEmpty(s)) {
            char[] arr_c = s.toCharArray();
            for(int v = 0; v < arr_c.length; ++v) {
                int v1 = arr_c[v];
                if((65 > v1 || v1 > 0x7A) && (0x30 > v1 || v1 > 58) && v1 != 46) {
                    try {
                        ab.b(u.a(), s, "errorPackage");
                    }
                    catch(Throwable unused_ex) {
                    }
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static String c(Context context0) {
    }

    public static String d(Context context0) {
    }

    public static String e(Context context0) {
    }

    public static String f(Context context0) {
    }

    private static String g(Context context0) {
    }

    private static String h(Context context0) throws PackageManager.NameNotFoundException {
        if(k.f == null || (k.f.equals(""))) {
            ApplicationInfo applicationInfo0 = context0.getPackageManager().getApplicationInfo("com.dji.industry.pilot", 0x80);
            if(applicationInfo0 == null || applicationInfo0.metaData == null) {
                return k.f;
            }
            String s = applicationInfo0.metaData.getString("com.amap.api.v2.apikey");
            k.f = s;
            if(s == null) {
                k.f = k.g(context0);
                return k.f;
            }
        }
        return k.f;
    }

    final class com.loc.k.1 implements Runnable {
        final Context a;
        final String b;

        com.loc.k.1(Context context0, String s) {
        }

        @Override
        public final void run() {
        }
    }

}

