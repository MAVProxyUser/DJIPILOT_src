package com.amap.api.mapcore.util;

import android.content.Context;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;

public class hb {
    public static final String a;
    static final String b;
    static final String c;
    static final String d;
    public static String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    private static long l;

    static {
    }

    public static String a(Context context0, String s) {
    }

    public static void a(Context context0) {

        final class com.amap.api.mapcore.util.hb.1 implements Runnable {
            final Context a;

            com.amap.api.mapcore.util.hb.1(Context context0) {
            }

            @Override
            public void run() {
                try {
                    he.b(this.a);
                    he.d(this.a);
                    he.c(this.a);
                    it.a(this.a);
                    ir.a(this.a);
                    return;
                }
                catch(RejectedExecutionException unused_ex) {
                    return;
                }
                catch(Throwable throwable0) {
                }
                hd.c(throwable0, "Lg", "proL");
            }
        }

    }

    public static void a(Context context0, String s, String s1) {
    }

    static boolean a(String s) {
    }

    static boolean a(String[] arr_s, String s) {
    }

    static List b(Context context0) {
    }

    public static void b(Context context0, String s) {
    }

    static boolean b(String[] arr_s, String s) {
        if(arr_s != null && s != null) {
            try {
                String s1 = s;
                int v;
                for(v = 0; true; ++v) {
                label_3:
                    if(v >= arr_s.length) {
                        return false;
                    }
                    s1 = s1.trim();
                    if((s1.startsWith("at ")) && (s1.contains(arr_s[v] + ".")) && (s1.endsWith(")"))) {
                        break;
                    }
                }
            }
            catch(Throwable throwable0) {
                throwable0.printStackTrace();
                return false;
            }
            if(!s1.contains("uncaughtException")) {
                return true;
            }
            ++v;
            goto label_3;
        }
        return false;
    }

    public static String c(Context context0, String s) {
    }
}

