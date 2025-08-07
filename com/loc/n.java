package com.loc;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build.VERSION;
import android.os.Build;
import android.os.IBinder;
import android.os.storage.StorageManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.io.Closeable;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

public final class n {
    public interface a {
        String a();

        String b();

        Map c();

        String d();
    }

    static final class b implements ServiceConnection {
        @Override  // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
        }

        @Override  // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName0) {
        }
    }

    static String a;
    static String b;
    public static boolean c;
    static String d;
    static boolean e;
    public static a f;
    static int g;
    static String h;
    static String i;
    private static String j;
    private static boolean k;
    private static volatile boolean l;
    private static String m;
    private static boolean n;
    private static String o;
    private static String p;
    private static String q;
    private static String r;
    private static String s;
    private static String t;
    private static boolean u;
    private static long v;
    private static int w;
    private static String x;
    private static String y;

    static {
    }

    public static String A(Context context0) {
    }

    public static int B(Context context0) {
    }

    static String C(Context context0) {
        try {
            return n.H(context0);
        }
        catch(Throwable unused_ex) {
            return "";
        }
    }

    static String D(Context context0) {
    }

    private static String E(Context context0) {
    }

    private static String F(Context context0) {
    }

    private static String G(Context context0) throws InvocationTargetException, IllegalAccessException {
        if(Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        if(n.y != null && !"".equals(n.y)) {
            return n.y;
        }
        if(!n.b(context0, u.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return n.y;
        }
        TelephonyManager telephonyManager0 = n.L(context0);
        if(telephonyManager0 == null) {
            return "";
        }
        Method method0 = u.a(telephonyManager0.getClass(), "UZ2V0U3Vic2NyaWJlcklk", new Class[0]);
        if(method0 != null) {
            n.y = (String)method0.invoke(telephonyManager0);
        }
        if(n.y == null) {
            n.y = "";
        }
        return n.y;
    }

    private static String H(Context context0) {
    }

    private static int I(Context context0) {
    }

    private static ConnectivityManager J(Context context0) {
        return (ConnectivityManager)context0.getSystemService("connectivity");
    }

    private static int K(Context context0) {
    }

    private static TelephonyManager L(Context context0) {
        return (TelephonyManager)context0.getSystemService("phone");
    }

    private static String M(Context context0) {
    }

    private static String N(Context context0) {
    }

    private static String O(Context context0) {
        if(Build.VERSION.SDK_INT < 9) {
            return null;
        }
        try {
            StorageManager storageManager0 = (StorageManager)context0.getSystemService("storage");
            Class class0 = Class.forName(u.c("SYW5kcm9pZC5vcy5zdG9yYWdlLlN0b3JhZ2VWb2x1bWU"));
            Method method0 = storageManager0.getClass().getMethod(u.c("MZ2V0Vm9sdW1lTGlzdA"));
            Method method1 = class0.getMethod(u.c("FZ2V0UGF0aA"));
            Method method2 = class0.getMethod(u.c("DaXNSZW1vdmFibGU"));
            Object object0 = method0.invoke(storageManager0);
            int v = Array.getLength(object0);
            for(int v1 = 0; true; ++v1) {
                if(v1 >= v) {
                    return null;
                }
                Object object1 = Array.get(object0, v1);
                String s = (String)method1.invoke(object1);
                boolean z = ((Boolean)method2.invoke(object1)).booleanValue();
                if(!z) {
                    return s;
                }
            }
        }
        catch(Throwable unused_ex) {
            return null;
        }
    }

    public static String a() {
    }

    public static String a(Context context0) {

        final class com.loc.n.1 implements Runnable {
            final Context a;

            com.loc.n.1(Context context0) {
            }

            @Override
            public final void run() {
            }
        }

    }

    public static String a(Context context0, String s) {
    }

    private static List a(List list0) {
    }

    private static void a(Closeable closeable0) {
        if(closeable0 != null) {
            try {
                closeable0.close();
            }
            catch(Throwable unused_ex) {
            }
        }
    }

    public static void a(String s) {
    }

    static boolean a(boolean z) {
        n.l = z;
        return z;
    }

    public static String b() {
    }

    public static String b(Context context0) {
    }

    static String b(String s) {
    }

    private static boolean b(Context context0, String s) {
    }

    public static String c(Context context0) {
    }

    public static void c() {
    }

    public static int d(Context context0) {
    }

    public static long d() {
    }

    public static int e(Context context0) {
    }

    public static String e() {
    }

    public static String f(Context context0) {
    }

    static boolean f() {
    }

    public static String g(Context context0) {

        final class com.loc.n.2 implements Runnable {
            final Context a;

            com.loc.n.2(Context context0) {
                this.a = context0;
                super();
            }

            @Override
            public final void run() {
            }
        }

    }

    static boolean g() {
    }

    private static String h() {
    }

    public static String h(Context context0) {
    }

    public static String i(Context context0) {
        if(Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        if(!TextUtils.isEmpty(n.p)) {
            return "";
        }
        if(!n.b(context0, "android.permission.READ_PHONE_STATE")) {
            return "";
        }
        try {
            if(Build.VERSION.SDK_INT >= 26) {
                return (String)u.a(Build.class, "MZ2V0U2VyaWFs", new Class[0]).invoke(Build.class);
            }
            if(Build.VERSION.SDK_INT >= 9) {
                n.p = Build.SERIAL;
            }
        }
        catch(Throwable unused_ex) {
        }
        return "";
    }

    public static String j(Context context0) {
    }

    static String k(Context context0) {
    }

    static String l(Context context0) {
    }

    public static String m(Context context0) {
    }

    static String[] n(Context context0) {
    }

    static String o(Context context0) {
    }

    static String p(Context context0) {
    }

    public static int q(Context context0) {
    }

    public static int r(Context context0) {
    }

    public static NetworkInfo s(Context context0) {
        if(!n.b(context0, "android.permission.ACCESS_NETWORK_STATE")) {
            return null;
        }
        ConnectivityManager connectivityManager0 = n.J(context0);
        return connectivityManager0 == null ? null : connectivityManager0.getActiveNetworkInfo();
    }

    static String t(Context context0) {
    }

    static String u(Context context0) {
    }

    public static String v(Context context0) {
        try {
            if(!n.b(context0, u.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
                return n.y;
            }
            TelephonyManager telephonyManager0 = n.L(context0);
            return telephonyManager0 == null ? "" : telephonyManager0.getNetworkOperatorName();
        }
        catch(Throwable unused_ex) {
            return "";
        }
    }

    public static String w(Context context0) {
        try {
            if(!n.b(context0, "android.permission.ACCESS_NETWORK_STATE")) {
                return "";
            }
            ConnectivityManager connectivityManager0 = n.J(context0);
            if(connectivityManager0 == null) {
                return "";
            }
            NetworkInfo networkInfo0 = connectivityManager0.getActiveNetworkInfo();
            return networkInfo0 == null ? "" : networkInfo0.getTypeName();
        }
        catch(Throwable unused_ex) {
            return "";
        }
    }

    public static String x(Context context0) {
    }

    public static String y(Context context0) {
        return n.x(context0) + "#" + n.a(context0);
    }

    public static String z(Context context0) {
        if(Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            if(n.t != null && !"".equals(n.t)) {
                return "";
            }
            if(!n.b(context0, "android.permission.READ_PHONE_STATE")) {
                return "";
            }
            TelephonyManager telephonyManager0 = n.L(context0);
            if(telephonyManager0 == null) {
                return "";
            }
            if(Build.VERSION.SDK_INT >= 26) {
                Method method0 = u.a(telephonyManager0.getClass(), "QZ2V0TWVpZA==", new Class[0]);
                if(method0 != null) {
                    n.t = (String)method0.invoke(telephonyManager0);
                }
            }
        }
        catch(Throwable unused_ex) {
        }
        return "";
    }
}

