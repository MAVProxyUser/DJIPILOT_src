package com.secneo.apkwrapper;

import android.app.Application;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import java.lang.reflect.Field;
import java.util.List;

public class H {
    static class a extends Handler {
        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    public static String ACFNAME;
    public static String APPNAME;
    public static String HAVEX86;
    public static String HAVEX8664;
    public static String ISMPAAS;
    public static String PKGNAME;
    public static ClassLoader cl;
    private static final Messenger mMessenger;
    private static Messenger mService;
    private static ServiceConnection sConnection;

    static {
        H.mMessenger = new Messenger(new a());
        H.mService = null;
        H.sConnection = new b();
    }

    public static Field GetField(Class class0, String s) {
    }

    static Messenger access$000() {
    }

    static Messenger access$002(Messenger messenger0) {
    }

    static Messenger access$100() {
    }

    public static native void attach(Application arg0, Context arg1) {
    }

    public static native void b(Context arg0, Application arg1) {
    }

    public static native void bb(Context arg0, Application arg1, Application arg2) {
    }

    public static int bytes2int(byte[] arr_b) {
        return arr_b[3] | ((arr_b[0] << 8 | arr_b[1]) << 8 | arr_b[2]) << 8;
    }

    public static native void c() {
    }

    public static native String d(String arg0) {
    }

    public static native Object[] e(Object arg0, List arg1, String arg2) {
    }

    public static void f(ClassLoader classLoader0, String s, String s1) {
    }

    public static void g(Object object0) {
    }

    private static int getArtSdk(Context context0) {
        long v;
        if(Build.VERSION.SDK_INT >= 0x1F) {
            try {
                v = context0.getPackageManager().getPackageInfo("com.google.android.art", 0x40000000).getLongVersionCode();
            }
            catch(Exception unused_ex) {
                v = 0L;
            }
            if(v == 0L) {
                try {
                    long v1 = context0.getPackageManager().getPackageInfo("com.android.art", 0x40000000).getLongVersionCode();
                    v = v1;
                }
                catch(Exception unused_ex) {
                }
            }
            if(v > 10L) {
                try {
                    return Integer.parseInt(String.valueOf(v).substring(0, 2));
                }
                catch(Exception unused_ex) {
                    return 0;
                }
            }
        }
        return 0;
    }

    private static int getRuntimeAbi() {
    }

    public static Object h(ClassLoader classLoader0) {
    }

    public static native void i() {
    }

    public static boolean isNeedLoadX86() {
    }

    public static String[] m(String[] arr_s, String s) {
        String[] arr_s1 = new String[(arr_s == null ? 0 : arr_s.length) + 1];
        if(arr_s == null) {
            arr_s1[0] = s;
            return arr_s1;
        }
        System.arraycopy(arr_s, 0, arr_s1, 0, arr_s.length);
        arr_s1[arr_s1.length - 1] = s;
        return arr_s1;
    }

    public static final native int mu() {
    }

    public static void ns(String s) {
    }

    public static final native int o(Context arg0) {
    }

    public static final native void p() {
    }

    public static final native int q() {
    }

    public static void stub() {
    }
}

