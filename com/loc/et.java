package com.loc;

import android.app.ActivityManager.RunningAppProcessInfo;
import android.app.ActivityManager;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.location.Location;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build.VERSION;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.DPoint;
import java.util.ArrayList;
import org.json.JSONObject;

public final class et {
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

    public static float a(AMapLocation aMapLocation0, AMapLocation aMapLocation1) {
        return et.a(new double[]{aMapLocation0.getLatitude(), aMapLocation0.getLongitude(), aMapLocation1.getLatitude(), aMapLocation1.getLongitude()});
    }

    public static float a(DPoint dPoint0, DPoint dPoint1) {
    }

    public static float a(double[] arr_f) {
    }

    public static int a(int v) {
    }

    public static int a(NetworkInfo networkInfo0) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static long a() {
        return System.currentTimeMillis();
    }

    public static Object a(Context context0, String s) {
    }

    public static String a(long v, String s) {
    }

    public static boolean a(long v, long v1) {
    }

    public static boolean a(Context context0) {
        if(context0 == null) {
            return false;
        }
        try {
            return et.c() >= 17 ? et.c(context0, "android.provider.Settings$Global") : et.c(context0, "android.provider.Settings$System");
        }
        catch(Throwable unused_ex) {
            return false;
        }
    }

    public static boolean a(SQLiteDatabase sQLiteDatabase0, String s) {
    }

    public static boolean a(Location location0, int v) {
    }

    public static boolean a(AMapLocation aMapLocation0) {
    }

    public static boolean a(dw dw0) {
    }

    public static boolean a(String s) {
    }

    public static boolean a(String s, String s1) {
    }

    public static boolean a(JSONObject jSONObject0, String s) {
        return u.a(jSONObject0, s);
    }

    public static byte[] a(int v, byte[] arr_b) {
        if(arr_b == null || arr_b.length < 2) {
            arr_b = new byte[2];
        }
        arr_b[0] = (byte)(v & 0xFF);
        arr_b[1] = (byte)((v & 0xFF00) >> 8);
        return arr_b;
    }

    public static byte[] a(long v) {
    }

    public static byte[] a(byte[] arr_b) {
    }

    public static String[] a(TelephonyManager telephonyManager0) {
    }

    public static double b(double f) {
    }

    public static int b(byte[] arr_b) {
    }

    public static long b() {
        return SystemClock.elapsedRealtime();
    }

    public static String b(int v) {
    }

    public static String b(Context context0) {
    }

    public static String b(TelephonyManager telephonyManager0) {
        int v = 0;
        if(telephonyManager0 != null) {
            try {
                v = telephonyManager0.getNetworkType();
            }
            catch(Throwable unused_ex) {
            }
        }
        switch(v) {
            case 0: {
                return "UNKWN";
            }
            case 1: {
                return "GPRS";
            }
            case 2: {
                return "EDGE";
            }
            case 3: {
                return "UMTS";
            }
            case 4: {
                return "CDMA";
            }
            case 5: {
                return "EVDO_0";
            }
            case 6: {
                return "EVDO_A";
            }
            case 7: {
                return "1xRTT";
            }
            case 8: {
                return "HSDPA";
            }
            case 9: {
                return "HSUPA";
            }
            case 10: {
                return "HSPA";
            }
            case 11: {
                return "IDEN";
            }
            case 12: {
                return "EVDO_B";
            }
            case 13: {
                return "LTE";
            }
            case 14: {
                return "EHRPD";
            }
            case 15: {
                return "HSPAP";
            }
            default: {
                return "UNKWN";
            }
        }
    }

    public static boolean b(long v, long v1) {
    }

    public static boolean b(Context context0, String s) {
    }

    public static boolean b(AMapLocation aMapLocation0) {
    }

    public static byte[] b(int v, byte[] arr_b) {
        if(arr_b == null || arr_b.length < 4) {
            arr_b = new byte[4];
        }
        for(int v1 = 0; v1 < arr_b.length; ++v1) {
            arr_b[v1] = (byte)(v >> v1 * 8 & 0xFF);
        }
        return arr_b;
    }

    public static byte[] b(String s) {
    }

    public static double c(double f) {
        return ((double)(((long)(f * 100.0)))) / 100.0;
    }

    public static int c() {
    }

    public static NetworkInfo c(Context context0) {
    }

    private static boolean c(Context context0, String s) throws Throwable {
    }

    public static byte[] c(String s) {
    }

    public static int d() {
    }

    public static ArrayList d(String s) {
        ArrayList arrayList0 = new ArrayList();
        if(!TextUtils.isEmpty(s)) {
            String[] arr_s = s.split("#");
            for(int v = 0; v < arr_s.length; ++v) {
                if((arr_s[v].contains(",nb")) || (arr_s[v].contains(",access"))) {
                    arrayList0.add(arr_s[v]);
                }
            }
        }
        return arrayList0;
    }

    public static boolean d(Context context0) {
        try {
            NetworkInfo networkInfo0 = et.c(context0);
            if(networkInfo0 != null) {
                boolean z = networkInfo0.isConnectedOrConnecting();
                return z;
            }
        }
        catch(Throwable unused_ex) {
        }
        return false;
    }

    public static double e(String s) throws NumberFormatException {
    }

    public static String e() {
    }

    public static boolean e(Context context0) {
        try {
            for(Object object0: ((ActivityManager)context0.getSystemService("activity")).getRunningAppProcesses()) {
                ActivityManager.RunningAppProcessInfo activityManager$RunningAppProcessInfo0 = (ActivityManager.RunningAppProcessInfo)object0;
                if(!activityManager$RunningAppProcessInfo0.processName.equals(k.c(context0))) {
                    continue;
                }
                return activityManager$RunningAppProcessInfo0.importance != 100;
            }
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "Utils", "isApplicationBroughtToBackground");
            return true;
        }
        return false;
    }

    public static float f(String s) throws NumberFormatException {
    }

    public static boolean f(Context context0) {
    }

    public static int g(String s) throws NumberFormatException {
    }

    public static boolean g(Context context0) {
    }

    public static int h(String s) throws NumberFormatException {
    }

    public static boolean h(Context context0) {
    }

    public static byte i(String s) throws NumberFormatException {
        return Byte.parseByte(s);
    }

    public static String i(Context context0) {
    }

    public static String j(Context context0) {
    }

    public static boolean k(Context context0) {
        return Build.VERSION.SDK_INT >= 28;
    }

    public static boolean l(Context context0) {
    }
}

