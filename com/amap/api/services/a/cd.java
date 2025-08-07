package com.amap.api.services.a;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import java.util.List;

public class cd {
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

        final class com.amap.api.services.a.cd.1 implements Runnable {
            final Context a;

            com.amap.api.services.a.cd.1(Context context0) {
                this.a = context0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    public static void a(Context context0, String s, String s1) {
        SharedPreferences.Editor sharedPreferences$Editor0 = context0.getSharedPreferences("AMSKLG_CFG", 0).edit();
        sharedPreferences$Editor0.putString(s, s1);
        sharedPreferences$Editor0.apply();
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
        return context0.getFilesDir().getAbsolutePath() + "/a/" + s;
    }
}

