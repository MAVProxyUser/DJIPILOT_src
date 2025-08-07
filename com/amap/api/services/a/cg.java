package com.amap.api.services.a;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class cg {
    private static WeakReference a;
    private static boolean b;
    private static WeakReference c;
    private static WeakReference d;
    private static String[] e;
    private static int f;
    private static boolean g;
    private static int h;
    private static bp i;

    static {
        cg.e = new String[10];
    }

    static bp a(Context context0, String s) {
        List list0 = cd.b(context0);
        if(list0 == null) {
            list0 = new ArrayList();
        }
        if(s != null && !"".equals(s)) {
            for(Object object0: list0) {
                bp bp0 = (bp)object0;
                if(!cd.a(bp0.f(), s)) {
                    continue;
                }
                return bp0;
            }
            if(s.contains("com.amap.api.col")) {
                try {
                    return bq.a();
                }
                catch(bf bf0) {
                    bf0.printStackTrace();
                }
            }
            if((s.contains("com.amap.co")) || (s.contains("com.amap.opensdk.co")) || (s.contains("com.amap.location"))) {
                try {
                    bp bp1 = bq.b();
                    bp1.a(true);
                    return bp1;
                }
                catch(bf bf1) {
                    bf1.printStackTrace();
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
    }

    private static void a(Context context0, bp bp0, int v, String s, String s1) {
    }

    private static void a(Context context0, ea ea0, String s) {

        final class com.amap.api.services.a.cg.1 implements Runnable {
            final Context a;
            final String b;
            final ea c;

            com.amap.api.services.a.cg.1(Context context0, String s, ea ea0) {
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

    static void a(bp bp0, Context context0, String s, String s1) {
        if(!cg.a(bp0)) {
            return;
        }
        if(s != null && !"".equals(s)) {
            cg.a(context0, bp0, 1, s, s1);
        }
    }

    private static void a(String s) {
    }

    private static boolean a(bp bp0) {
    }

    private static String b() {
    }

    static void b(Context context0) {
        dy dy0 = new dy(cg.b);
        cg.b = false;
        cg.a(context0, dy0, "c");
    }

    static void c(Context context0) {
    }

    static void d(Context context0) {
    }
}

