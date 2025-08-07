package com.amap.api.mapcore.util;

import android.content.Context;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.Random;
import org.json.JSONObject;

public final class jz {
    static WifiManager a;
    private static int b;
    private static String[] c;
    private static String[] d;
    private static String e;
    private static boolean f;

    static {
    }

    public static double a(double f) {
    }

    public static float a(float f) {
    }

    public static float a(double[] arr_f) {
    }

    public static int a(int v) {
    }

    public static int a(NetworkInfo networkInfo0) {
    }

    public static long a() {
    }

    public static Object a(Context context0, String s) {
    }

    public static boolean a(Context context0) {
    }

    public static boolean a(String s) {
    }

    public static boolean a(JSONObject jSONObject0, String s) {
    }

    public static byte[] a(int v, byte[] arr_b) {
    }

    public static byte[] a(long v) {
    }

    public static byte[] a(byte[] arr_b) {
        return gn.b(arr_b);
    }

    public static String[] a(TelephonyManager telephonyManager0) {
        int v2;
        int v;
        String s = telephonyManager0 == null ? null : telephonyManager0.getNetworkOperator();
        String[] arr_s = {"0", "0"};
        if(TextUtils.isEmpty(s)) {
            v = 0;
        }
        else {
            v = !TextUtils.isDigitsOnly(s) || s.length() <= 4 ? 0 : 1;
        }
        if(v != 0) {
            arr_s[0] = s.substring(0, 3);
            char[] arr_c = s.substring(3).toCharArray();
            int v1;
            for(v1 = 0; v1 < arr_c.length && (Character.isDigit(arr_c[v1])); ++v1) {
            }
            arr_s[1] = s.substring(3, v1 + 3);
        }
        try {
            v2 = Integer.parseInt(arr_s[0]);
        }
        catch(Throwable throwable0) {
            jv.a(throwable0, "Utils", "getMccMnc");
            v2 = 0;
        }
        if(v2 == 0) {
            arr_s[0] = "0";
        }
        if(!"0".equals(arr_s[0]) && !"0".equals(arr_s[1])) {
            jz.c = arr_s;
            return arr_s;
        }
        if(("0".equals(arr_s[0])) && ("0".equals(arr_s[1]))) {
            return jz.c == null ? arr_s : jz.c;
        }
        return arr_s;
    }

    public static double b(double f) {
    }

    public static long b() {
        return SystemClock.elapsedRealtime();
    }

    public static String b(int v) {
    }

    public static String b(Context context0) {
    }

    public static String b(TelephonyManager telephonyManager0) {
    }

    private static boolean b(Context context0, String s) throws Throwable {
    }

    public static byte[] b(int v, byte[] arr_b) {
    }

    public static byte[] b(String s) {
    }

    private static double c(double f) {
        return ((double)(((long)(f * 1000000.0)))) / 1000000.0;
    }

    public static int c() {
    }

    public static boolean c(Context context0) {
    }

    public static byte[] c(String s) {
    }

    public static int d() {
        return new Random().nextInt(0x10000) - 0x8000;
    }

    public static int d(String s) throws NumberFormatException {
    }

    public static String d(Context context0) {
        String s = gg.n(context0);
        if((TextUtils.isEmpty(s)) || (s.equals("00:00:00:00:00:00"))) {
            s = jy.a(context0);
        }
        if(TextUtils.isEmpty(s)) {
            s = "00:00:00:00:00:00";
        }
        if(!jz.f) {
            jy.a(context0, s);
            jz.f = true;
        }
        return s;
    }

    public static byte e(String s) throws NumberFormatException {
    }

    public static boolean e(Context context0) {
    }
}

