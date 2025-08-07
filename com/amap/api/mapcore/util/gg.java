package com.amap.api.mapcore.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build.VERSION;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.io.Closeable;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

public class gg {
    public interface a {
        String a();

        String a(Context arg1, String arg2);

        String a(String arg1, String arg2, String arg3, String arg4);

        Map b();
    }

    static class b implements ServiceConnection {
        @Override  // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
            Parcel parcel0 = Parcel.obtain();
            Parcel parcel1 = Parcel.obtain();
            try {
                parcel0.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                iBinder0.transact(1, parcel0, parcel1, 0);
                parcel1.readException();
                gg.a(parcel1.readString());
            }
            catch(Throwable throwable0) {
                try {
                    gg.a(true);
                    ha.a(throwable0, "oa", "hwtr");
                }
                catch(Throwable throwable1) {
                    parcel1.recycle();
                    parcel0.recycle();
                    throw throwable1;
                }
            }
            parcel1.recycle();
            parcel0.recycle();
        }

        @Override  // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName0) {
        }
    }

    static String a;
    static String b;
    static volatile boolean c;
    public static boolean d;
    static String e;
    static boolean f;
    public static a g;
    static int h;
    static String i;
    static String j;
    private static String k;
    private static boolean l;
    private static volatile boolean m;
    private static String n;
    private static boolean o;
    private static String p;
    private static String q;
    private static String r;
    private static String s;
    private static String t;
    private static String u;
    private static boolean v;
    private static long w;
    private static int x;
    private static String y;
    private static String z;

    static {
    }

    static String A(Context context0) {
    }

    static String B(Context context0) {
    }

    private static String C(Context context0) {
    }

    private static String D(Context context0) {
    }

    private static String E(Context context0) throws InvocationTargetException, IllegalAccessException {
    }

    private static String F(Context context0) {
    }

    private static String G(Context context0) {
    }

    private static int H(Context context0) {
    }

    private static ConnectivityManager I(Context context0) {
    }

    private static String J(Context context0) {
    }

    private static int K(Context context0) {
    }

    private static TelephonyManager L(Context context0) {
    }

    private static String M(Context context0) {
        if(!gg.c) {
            return "";
        }
        String s = null;
        try {
            s = gg.N(context0);
        }
        catch(Throwable unused_ex) {
        }
        if(TextUtils.isEmpty(s)) {
            gg.c = false;
            return "";
        }
        try {
            byte[] arr_b = "\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000".getBytes("UTF-8");
            byte[] arr_b1 = gh.b(s);
            return new String(gh.a("amapadiuamapadiuamapadiuamapadiu".getBytes("UTF-8"), arr_b1, arr_b), "UTF-8");
        }
        catch(Throwable unused_ex) {
            gg.c = false;
            return "";
        }
    }

    private static String N(Context context0) {
    }

    private static String O(Context context0) {
        return context0 == null ? "" : context0.getSharedPreferences(gn.c("SU2hhcmVkUHJlZmVyZW5jZUFkaXU"), 0).getString(gk.b(gn.c("RYW1hcF9kZXZpY2VfYWRpdQ")), "");
    }

    private static String P(Context context0) {
    }

    public static String a() {
    }

    public static String a(Context context0) {
    }

    public static String a(Context context0, String s, boolean z) {
    }

    private static String a(Context context0, boolean z) {
        if(Build.VERSION.SDK_INT < 9) {
            return null;
        }
        try {
            StorageManager storageManager0 = (StorageManager)context0.getSystemService("storage");
            Method method0 = storageManager0.getClass().getMethod("getVolumeList");
            Method method1 = StorageVolume.class.getMethod("getPath");
            Method method2 = StorageVolume.class.getMethod("isRemovable");
            Object object0 = method0.invoke(storageManager0);
            int v = Array.getLength(object0);
            for(int v1 = 0; true; ++v1) {
                if(v1 >= v) {
                    return null;
                }
                Object object1 = Array.get(object0, v1);
                String s = (String)method1.invoke(object1);
                boolean z1 = ((Boolean)method2.invoke(object1)).booleanValue();
                if(z == z1) {
                    return s;
                }
            }
        }
        catch(Throwable unused_ex) {
            return null;
        }
    }

    static String a(String s) {
    }

    private static List a(List list0) {
        int v = list0.size();
        for(int v1 = 0; v1 < v - 1; ++v1) {
            for(int v2 = 1; v2 < v - v1; ++v2) {
                if(((ScanResult)list0.get(v2 - 1)).level > ((ScanResult)list0.get(v2)).level) {
                    ScanResult scanResult0 = (ScanResult)list0.get(v2 - 1);
                    list0.set(v2 - 1, list0.get(v2));
                    list0.set(v2, scanResult0);
                }
            }
        }
        return list0;
    }

    public static void a(a gg$a0) {
        if(gg.g == null) {
            gg.g = gg$a0;
        }
    }

    private static void a(Closeable closeable0) {
    }

    private static boolean a(Context context0, String s) {
    }

    static boolean a(boolean z) {
    }

    public static a b() {
    }

    public static String b(Context context0) {

        final class com.amap.api.mapcore.util.gg.1 implements Runnable {
            final Context a;

            com.amap.api.mapcore.util.gg.1(Context context0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public static String c(Context context0) {
    }

    public static void c() {
    }

    public static long d() {
    }

    public static String d(Context context0) {
        if(Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            return gg.J(context0);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return "";
        }
    }

    public static int e(Context context0) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static String e() {
    }

    public static int f(Context context0) {
    }

    private static String f() {
    }

    public static String g(Context context0) {
    }

    public static String h(Context context0) {
        try {
            if(gg.o) {
                return "";
            }
            if(!TextUtils.isEmpty(gg.n)) {
                return gg.n;
            }
            if(Looper.getMainLooper() == Looper.myLooper()) {
                hd.d().submit(new Runnable(context0) {
                    final Context a;

                    {
                        this.a = context0;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                });
                return gg.n;
            }
            return gg.D(context0);
        }
        catch(Throwable unused_ex) {
            return gg.n;
        }
    }

    public static String i(Context context0) {
    }

    public static String j(Context context0) {
        if(Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        if(!TextUtils.isEmpty(gg.q)) {
            return gg.q;
        }
        if(!gg.a(context0, gn.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return "";
        }
        try {
            if(Build.VERSION.SDK_INT >= 26) {
                return (String)gn.a(Build.class, "MZ2V0U2VyaWFs", new Class[0]).invoke(Build.class);
            }
            if(Build.VERSION.SDK_INT >= 9) {
                gg.q = Build.SERIAL;
            }
        }
        catch(Throwable unused_ex) {
        }
        return gg.q == null ? "" : gg.q;
    }

    public static String k(Context context0) {
    }

    static String l(Context context0) {
    }

    static String m(Context context0) {
        StringBuilder stringBuilder0 = new StringBuilder();
        if(context0 != null) {
            try {
                if(gg.a(context0, "android.permission.ACCESS_WIFI_STATE")) {
                    WifiManager wifiManager0 = (WifiManager)context0.getSystemService("wifi");
                    if(wifiManager0 == null) {
                        return "";
                    }
                    if(!wifiManager0.isWifiEnabled()) {
                        return stringBuilder0.toString();
                    }
                    List list0 = wifiManager0.getScanResults();
                    if(list0 == null || list0.size() == 0) {
                        return stringBuilder0.toString();
                    }
                    List list1 = gg.a(list0);
                    int v1 = 1;
                    for(int v = 0; true; ++v) {
                        if(v >= list1.size() || v >= 7) {
                            return stringBuilder0.toString();
                        }
                        ScanResult scanResult0 = (ScanResult)list1.get(v);
                        if(v1 == 0) {
                            stringBuilder0.append(";");
                        }
                        else {
                            v1 = 0;
                        }
                        stringBuilder0.append(scanResult0.BSSID);
                    }
                }
            }
            catch(Throwable unused_ex) {
                return stringBuilder0.toString();
            }
        }
        return stringBuilder0.toString();
    }

    public static String n(Context context0) {
    }

    static String[] o(Context context0) {
    }

    static String p(Context context0) {
    }

    public static int q(Context context0) {
    }

    public static int r(Context context0) {
    }

    public static NetworkInfo s(Context context0) {
    }

    static String t(Context context0) {
        try {
            NetworkInfo networkInfo0 = gg.s(context0);
            return networkInfo0 == null ? null : networkInfo0.getExtraInfo();
        }
        catch(Throwable unused_ex) {
            return null;
        }
    }

    static String u(Context context0) {
    }

    public static String v(Context context0) {
    }

    public static String w(Context context0) {
    }

    public static String x(Context context0) {
        if(Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            if(gg.u != null && !"".equals(gg.u)) {
                return gg.u;
            }
            if(!gg.a(context0, gn.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
                return gg.u;
            }
            TelephonyManager telephonyManager0 = gg.L(context0);
            if(telephonyManager0 == null) {
                return "";
            }
            if(Build.VERSION.SDK_INT >= 26) {
                Method method0 = gn.a(telephonyManager0.getClass(), "QZ2V0TWVpZA==", new Class[0]);
                if(method0 != null) {
                    gg.u = (String)method0.invoke(telephonyManager0);
                }
                if(gg.u == null) {
                    gg.u = "";
                }
            }
        }
        catch(Throwable unused_ex) {
        }
        return gg.u;
    }

    public static String y(Context context0) {
        try {
            return gg.E(context0);
        }
        catch(Throwable unused_ex) {
            return "";
        }
    }

    public static int z(Context context0) {
    }
}

