package com.amap.api.services.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.Build.VERSION;
import android.os.Build;
import android.os.IBinder;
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

public class bk {
    public interface a {
        String a();

        String a(Context arg1, String arg2);

        String a(String arg1, String arg2, String arg3, String arg4);

        Map b();
    }

    static class b implements ServiceConnection {
        @Override  // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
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

    private static String A(Context context0) {
    }

    private static String B(Context context0) {
        int v = 0;
        if("xiaomi".equalsIgnoreCase(Build.MANUFACTURER)) {
            try {
                Class class0 = Class.forName("com.android.id.impl.IdProviderImpl");
                Object object0 = class0.newInstance();
                Object object1 = class0.getMethod("getOAID", Context.class).invoke(object0, context0);
                if(object1 != null) {
                    bk.n = (String)object1;
                    return "";
                }
            }
            catch(Throwable unused_ex) {
                bk.o = true;
                return "";
            }
        }
        else {
            if("huawei".equalsIgnoreCase(Build.MANUFACTURER)) {
                try {
                    Intent intent0 = new Intent();
                    intent0.setAction("com.uodis.opendevice.OPENIDS_SERVICE");
                    intent0.setPackage("com.huawei.hwid");
                    b bk$b0 = new b();
                    if(!context0.bindService(intent0, bk$b0, 1)) {
                        return "";
                    }
                    while(v < 100) {
                        ++v;
                        Thread.sleep(15L);
                    }
                    context0.unbindService(bk$b0);
                    return "";
                }
                catch(Throwable throwable0) {
                    cc.a(throwable0, "oa", "hw");
                    bk.o = true;
                    return "";
                }
                return "";
            }
            if("OPPO".equalsIgnoreCase(Build.MANUFACTURER)) {
                bk.o = true;
                return "";
            }
            bk.o = true;
        }
        return "";
    }

    private static String C(Context context0) throws InvocationTargetException, IllegalAccessException {
    }

    private static String D(Context context0) {
    }

    private static String E(Context context0) {
    }

    private static int F(Context context0) {
    }

    private static ConnectivityManager G(Context context0) {
    }

    private static String H(Context context0) {
    }

    private static int I(Context context0) {
    }

    private static TelephonyManager J(Context context0) {
    }

    private static String K(Context context0) {
    }

    private static String L(Context context0) {
        try {
            String s = bk.N(context0);
            return TextUtils.isEmpty(s) ? bk.M(context0) : s;
        }
        catch(Throwable unused_ex) {
            return bk.M(context0);
        }
    }

    private static String M(Context context0) {
    }

    private static String N(Context context0) {
    }

    public static String a() {
    }

    public static String a(Context context0) {
    }

    public static String a(Context context0, String s, boolean z) {
        StringBuilder stringBuilder0;
        Method method1;
        Method method0;
        TelephonyManager telephonyManager0;
        if(Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            if(Build.VERSION.SDK_INT < 21) {
                return "";
            }
            if(!TextUtils.isEmpty(bk.i)) {
                return bk.i;
            }
            if(!z && bk.h >= 0 && bk.h < 2) {
                return "";
            }
            telephonyManager0 = bk.J(context0);
            if(bk.h == -1) {
                method0 = bq.a(TelephonyManager.class, "UZ2V0UGhvbmVDb3VudA=", new Class[0]);
                goto label_11;
            }
            goto label_18;
        }
        catch(Throwable unused_ex) {
            return "";
        }
    label_11:
        if(method0 == null) {
            goto label_17;
        }
        else {
            try {
                bk.h = (int)(((Integer)method0.invoke(telephonyManager0)));
                goto label_18;
            }
            catch(Throwable unused_ex) {
            }
            try {
                bk.h = 0;
                goto label_18;
            label_17:
                bk.h = 0;
            label_18:
                if(!z && bk.h <= 1) {
                    return "";
                }
                method1 = bq.a(TelephonyManager.class, "MZ2V0SW1laQ=", new Class[]{Integer.TYPE});
                if(method1 == null) {
                    bk.h = 0;
                    return "";
                }
                stringBuilder0 = new StringBuilder();
                goto label_25;
            }
            catch(Throwable unused_ex) {
                return "";
            }
        }
        goto label_18;
    label_25:
        try {
            for(int v = 0; v < bk.h; ++v) {
                stringBuilder0.append(((String)method1.invoke(telephonyManager0, v)));
                stringBuilder0.append(s);
            }
        }
        catch(Throwable unused_ex) {
        }
        try {
            String s1 = stringBuilder0.toString();
            if(s1.length() == 0) {
                bk.h = 0;
                return "";
            }
            bk.i = s1.substring(0, s1.length() - 1);
            return bk.i;
        }
        catch(Throwable unused_ex) {
        }
        return "";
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
    }

    public static void a(a bk$a0) {
    }

    private static void a(Closeable closeable0) {
    }

    private static boolean a(Context context0, String s) {
        return context0 != null && context0.checkCallingOrSelfPermission(s) == 0;
    }

    static boolean a(boolean z) {
    }

    public static a b() {
    }

    public static String b(Context context0) {

        final class com.amap.api.services.a.bk.1 implements Runnable {
            final Context a;

            com.amap.api.services.a.bk.1(Context context0) {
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
    }

    public static int e(Context context0) {
        try {
            return bk.I(context0);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return -1;
        }
    }

    public static String e() {
    }

    public static int f(Context context0) {
    }

    private static String f() {
    }

    public static String g(Context context0) {
    }

    public static String h(Context context0) {

        final class com.amap.api.services.a.bk.2 implements Runnable {
            final Context a;

            com.amap.api.services.a.bk.2(Context context0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public static String i(Context context0) {
    }

    public static String j(Context context0) {
    }

    public static String k(Context context0) {
    }

    static String l(Context context0) {
        if(context0 != null) {
            try {
                if(bk.a(context0, bq.c("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF"))) {
                    WifiManager wifiManager0 = (WifiManager)context0.getSystemService("wifi");
                    if(wifiManager0 == null) {
                        return "";
                    }
                    if(wifiManager0.isWifiEnabled()) {
                        return wifiManager0.getConnectionInfo().getBSSID();
                    }
                }
            }
            catch(Throwable unused_ex) {
                return "";
            }
        }
        return "";
    }

    static String m(Context context0) {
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

    static String s(Context context0) {
    }

    public static String t(Context context0) {
    }

    public static String u(Context context0) {
    }

    public static String v(Context context0) {
        if(Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            if(bk.u != null && !"".equals(bk.u)) {
                return bk.u;
            }
            if(!bk.a(context0, bq.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
                return bk.u;
            }
            TelephonyManager telephonyManager0 = bk.J(context0);
            if(telephonyManager0 == null) {
                return "";
            }
            if(Build.VERSION.SDK_INT >= 26) {
                Method method0 = bq.a(telephonyManager0.getClass(), "QZ2V0TWVpZA==", new Class[0]);
                if(method0 != null) {
                    bk.u = (String)method0.invoke(telephonyManager0);
                }
                if(bk.u == null) {
                    bk.u = "";
                }
            }
        }
        catch(Throwable unused_ex) {
        }
        return bk.u;
    }

    public static String w(Context context0) {
    }

    public static int x(Context context0) {
    }

    static String y(Context context0) {
    }

    static String z(Context context0) {
    }
}

