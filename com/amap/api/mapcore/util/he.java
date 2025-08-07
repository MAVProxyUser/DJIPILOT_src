package com.amap.api.mapcore.util;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class he {
    private static WeakReference a;
    private static boolean b;
    private static WeakReference c;
    private static WeakReference d;
    private static String[] e;
    private static int f;
    private static boolean g;
    private static int h;
    private static gm i;

    static {
    }

    static gm a(Context context0, String s) {
        List list0 = hb.b(context0);
        if(list0 == null) {
            list0 = new ArrayList();
        }
        if(s != null && !"".equals(s)) {
            for(Object object0: list0) {
                gm gm0 = (gm)object0;
                if(!hb.a(gm0.g(), s)) {
                    continue;
                }
                return gm0;
            }
            if(s.contains("com.amap.api.col")) {
                try {
                    return gn.a();
                }
                catch(gb gb0) {
                    gb0.printStackTrace();
                }
            }
            if((s.contains("com.amap.co")) || (s.contains("com.amap.opensdk.co")) || (s.contains("com.amap.location"))) {
                try {
                    gm gm1 = gn.b();
                    gm1.a(true);
                    return gm1;
                }
                catch(gb gb1) {
                    gb1.printStackTrace();
                    return null;
                }
            }
        }
        return null;
    }

    private static String a(Throwable throwable0) {
    }

    static String a(List list0) {
    }

    static WeakReference a() {
    }

    static void a(Context context0) {
        List list0 = hb.b(context0);
        if(list0 != null && list0.size() != 0) {
            String s = he.a(list0);
            if(s != null && !"".equals(s)) {
                gm gm0 = he.i;
                if(gm0 != null) {
                    he.a(context0, gm0, 2, "ANR", s);
                }
            }
        }
    }

    private static void a(Context context0, gm gm0, int v, String s, String s1) {
    }

    public static void a(Context context0, gm gm0, String s, int v, String s1, String s2) {
    }

    private static void a(Context context0, jh jh0, String s) {

        final class com.amap.api.mapcore.util.he.1 implements Runnable {
            final Context a;
            final String b;
            final jh c;

            com.amap.api.mapcore.util.he.1(Context context0, String s, jh jh0) {
                this.a = context0;
                this.b = s;
                this.c = jh0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    private static void a(Context context0, String s, String s1, String s2) {
    }

    public static void a(Context context0, Throwable throwable0, int v, String s, String s1) {
    }

    static void a(gm gm0, Context context0, String s, String s1) {
    }

    private static void a(String s) {
    }

    private static boolean a(gm gm0) {
    }

    private static String b() {
    }

    static void b(Context context0) {
        jf jf0 = new jf(he.b);
        he.b = false;
        he.a(context0, jf0, "c");
    }

    static void c(Context context0) {
    }

    static void d(Context context0) {
    }
}

