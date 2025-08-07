package com.amap.api.mapcore.util;

import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import java.io.File;
import java.io.FileInputStream;

public class gc {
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

    static boolean a() {
    }

    private static boolean a(String s) {
    }

    public static String b(Context context0) {
        try {
            if(!"".equals(gc.c)) {
                return gc.c;
            }
            PackageManager packageManager0 = context0.getPackageManager();
            gc.c = (String)packageManager0.getApplicationLabel(packageManager0.getApplicationInfo("com.dji.industry.pilot", 0));
        }
        catch(Throwable throwable0) {
            ha.a(throwable0, "AI", "gAN");
        }
        return gc.c;
    }

    private static void b(Context context0, String s) {

        final class com.amap.api.mapcore.util.gc.1 implements Runnable {
            final Context a;
            final String b;

            com.amap.api.mapcore.util.gc.1(Context context0, String s) {
                this.a = context0;
                this.b = s;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    public static String c(Context context0) {
    }

    public static String d(Context context0) {
    }

    public static String e(Context context0) {
    }

    public static String f(Context context0) {
        try {
            gd.a(context0);
        }
        catch(Throwable unused_ex) {
        }
        try {
            return gc.h(context0);
        }
        catch(Throwable throwable0) {
            ha.a(throwable0, "AI", "gKy");
            return gc.f;
        }
    }

    private static String g(Context context0) {
        String s;
        Throwable throwable1;
        FileInputStream fileInputStream0;
        File file0 = new File(hb.c(context0, "k.store"));
        if(!file0.exists()) {
            return "";
        }
        try {
            fileInputStream0 = new FileInputStream(file0);
        }
        catch(Throwable throwable0) {
            fileInputStream0 = null;
            throwable1 = throwable0;
            goto label_15;
        }
        try {
            byte[] arr_b = new byte[fileInputStream0.available()];
            fileInputStream0.read(arr_b);
            s = gn.a(arr_b);
            goto label_40;
        }
        catch(Throwable throwable1) {
        }
        try {
        label_15:
            ha.a(throwable1, "AI", "gKe");
        }
        catch(Throwable throwable2) {
            goto label_23;
        }
        try {
            if(file0.exists()) {
                file0.delete();
            }
            goto label_32;
        }
        catch(Throwable throwable3) {
        }
        try {
            throwable3.printStackTrace();
            goto label_32;
        }
        catch(Throwable throwable2) {
        }
    label_23:
        if(fileInputStream0 != null) {
            try {
                fileInputStream0.close();
                throw throwable2;
            }
            catch(Throwable throwable4) {
            }
            throwable4.printStackTrace();
        }
        throw throwable2;
    label_32:
        if(fileInputStream0 != null) {
            try {
                fileInputStream0.close();
            }
            catch(Throwable throwable5) {
                throwable5.printStackTrace();
            }
            return "";
        }
        return "";
    label_40:
        if(s.length() != 0x20) {
            s = "";
        }
        try {
            fileInputStream0.close();
        }
        catch(Throwable throwable6) {
            throwable6.printStackTrace();
        }
        return s;
    }

    private static String h(Context context0) throws PackageManager.NameNotFoundException {
    }
}

