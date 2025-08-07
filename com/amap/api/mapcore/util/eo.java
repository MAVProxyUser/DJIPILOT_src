package com.amap.api.mapcore.util;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

public class eo {
    private static boolean a;
    private static boolean b;
    private static boolean c;
    private static boolean d;
    private static boolean e;
    private static boolean f;
    private static boolean g;
    private static boolean h;
    private static boolean i;
    private static HashMap j;

    static {
    }

    private static String a(Map map0) {
    }

    private static String a(boolean z) {
        return "{\"Quest\":" + z + "}";
    }

    public static void a(Context context0) {
        if(eo.c) {
            return;
        }
        try {
            new HashMap().put("amap_3dmap_heatmap", Integer.valueOf(1));
            eo.a(context0, "O009", "{\"amap_3dmap_heatmap\":1}");
            eo.c = true;
        }
        catch(Throwable unused_ex) {
        }
    }

    public static void a(Context context0, long v) {
    }

    public static void a(Context context0, String s) {
    }

    private static void a(Context context0, String s, String s1) {
    }

    public static void a(Context context0, boolean z) {
        try {
            String s = eo.a(z);
            is is0 = new is(context0, "3dmap", "7.3.0", "O001");
            is0.a(s);
            it.a(is0, context0);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public static void b(Context context0) {
    }

    public static void b(Context context0, boolean z) {
    }

    public static void c(Context context0) {
    }

    public static void c(Context context0, boolean z) {
    }

    public static void d(Context context0) {
    }

    public static void e(Context context0) {
    }

    public static void f(Context context0) {
    }

    public static void g(Context context0) {
        if(eo.i) {
            return;
        }
        try {
            new HashMap().put("amap_3dmap_buildingoverlay", Integer.valueOf(1));
            eo.a(context0, "O015", "{\"amap_3dmap_buildingoverlay\":1}");
            eo.i = true;
        }
        catch(Throwable unused_ex) {
        }
    }
}

