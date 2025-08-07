package com.loc;

import android.content.Context;
import android.os.Build.VERSION;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.util.Map;
import org.json.JSONObject;

public final class u {
    static String a;
    private static final String[] b;
    private static final String[] c;

    static {
    }

    public static t a() throws j {
        return new a("collection", "1.0", "AMap_collection_1.0").a(new String[]{"com.amap.api.collection"}).a();
    }

    public static String a(long v) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static String a(long v, String s) {
    }

    public static String a(Context context0) {
    }

    public static String a(Throwable throwable0) {
    }

    public static String a(Map map0) {
    }

    public static String a(byte[] arr_b) {
    }

    public static Method a(Class class0, String s, Class[] arr_class) {
    }

    public static void a(Context context0, String s, String s1, JSONObject jSONObject0) {
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream0, byte b, byte[] arr_b) {
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream0, String s) {
    }

    public static boolean a(Context context0, String s) {
        if(context0 == null) {
            return false;
        }
        if(context0.checkCallingOrSelfPermission(s) != 0) {
            return false;
        }
        if(Build.VERSION.SDK_INT >= 23) {
            try {
                int v = (int)(((Integer)context0.getClass().getMethod("checkSelfPermission", String.class).invoke(context0, s)));
                return v == 0;
            }
            catch(Throwable unused_ex) {
                return true;
            }
        }
        return true;
    }

    public static boolean a(JSONObject jSONObject0, String s) {
        return jSONObject0 != null && (jSONObject0.has(s));
    }

    public static byte[] a(int v) {
    }

    public static byte[] a(String s) {
    }

    public static t b() throws j {
    }

    public static String b(String s) {
    }

    public static String b(Map map0) {
    }

    public static boolean b(Context context0) {
    }

    public static byte[] b(byte[] arr_b) {
        try {
            return u.h(arr_b);
        }
        catch(Throwable throwable0) {
            y.a(throwable0, "ut", "gZp");
            return new byte[0];
        }
    }

    // String Decryptor: 10 succeeded, 0 failed
    public static String c(String s) {
    }

    // String Decryptor: 2 succeeded, 0 failed
    public static byte[] c() {
    }

    public static byte[] c(byte[] arr_b) {
    }

    static PublicKey d() throws CertificateException, InvalidKeySpecException, NoSuchAlgorithmException, NullPointerException, IOException {
    }

    public static byte[] d(String s) {
    }

    public static byte[] d(byte[] arr_b) {
    }

    private static String e(String s) {
    }

    static String e(byte[] arr_b) {
    }

    static String f(byte[] arr_b) {
    }

    private static void f(String s) {
    }

    public static String g(byte[] arr_b) {
    }

    private static byte[] h(byte[] arr_b) throws IOException, Throwable {
    }
}

