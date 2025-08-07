package dji.internal;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;

public class DJIAnalyticsSharedPrefs {
    private static final String jjq;
    private static final String jjr;
    private static final long jjs;
    private static final int jjt;
    private static final boolean jju;
    private static SharedPreferences jjv;
    private static SharedPreferences.Editor jjw;

    public static void Cc(String s, String s1) {
    }

    public static void Kkk(String s, int v) {
    }

    public static void Wwwwww(String s, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(String s, long v) {
    }

    public static boolean containsKey(String s) {
    }

    public static void init(Context context0) {
        if(context0 != null) {
            DJIAnalyticsSharedPrefs.jjv = context0.getSharedPreferences("dji.internal.analytics", 0);
        }
    }

    public static String vo(String s) {
    }

    public static int vp(String s) {
        return DJIAnalyticsSharedPrefs.jjv == null ? 0 : DJIAnalyticsSharedPrefs.jjv.getInt(s, 0);
    }

    public static long vq(String s) {
    }

    public static boolean vr(String s) {
        return DJIAnalyticsSharedPrefs.jjv == null ? false : DJIAnalyticsSharedPrefs.jjv.getBoolean(s, false);
    }
}

