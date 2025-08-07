package com.amap.api.mapcore.util;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.util.Map;
import org.json.JSONObject;

public class gn {
    static String a;
    private static final String[] b;
    private static final String[] c;

    static {
    }

    public static gm a() throws gb {
        return new a("collection", "1.0", "AMap_collection_1.0").a(new String[]{"com.amap.api.collection"}).a();
    }

    public static String a(long v) {
    }

    public static String a(long v, String s) {
    }

    public static String a(Context context0) {
    }

    public static String a(Throwable throwable0) {
    }

    static String a(Map map0) {
    }

    public static String a(byte[] arr_b) {
    }

    public static Method a(Class class0, String s, Class[] arr_class) {
        try {
            return class0.getDeclaredMethod(gn.c(s), arr_class);
        }
        catch(Throwable unused_ex) {
            return null;
        }
    }

    public static void a(Context context0, String s, String s1, JSONObject jSONObject0) {
        String s7;
        String s6;
        String s2 = "";
        String s3 = gc.e(context0);
        String s4 = gk.b(s3);
        String s5 = gc.a(context0);
        try {
            if(jSONObject0.has("info")) {
                s6 = jSONObject0.getString("info");
                s7 = "请在高德开放平台官网中搜索\"" + s6 + "\"相关内容进行解决";
            }
            else {
                goto label_11;
            }
            goto label_13;
        }
        catch(Throwable unused_ex) {
            s7 = "";
            goto label_26;
        }
    label_11:
        s6 = "";
        s7 = "";
        try {
        label_13:
            if("INVALID_USER_SCODE".equals(s6)) {
                String s8 = jSONObject0.has("sec_code") ? jSONObject0.getString("sec_code") : "";
                if(jSONObject0.has("sec_code_debug")) {
                    s2 = jSONObject0.getString("sec_code_debug");
                }
                if((s4.equals(s8)) || (s4.equals(s2))) {
                    s7 = "请在高德开放平台官网中搜索\"请求内容过长导致业务调用失败\"相关内容进行解决";
                }
            }
            else if("INVALID_USER_KEY".equals(s6)) {
                if(jSONObject0.has("key")) {
                    s2 = jSONObject0.getString("key");
                }
                if(s2.length() > 0 && !s5.equals(s2)) {
                    s7 = "请在高德开放平台官网上发起技术咨询工单—>账号与Key问题，咨询INVALID_USER_KEY如何解决";
                }
            }
        }
        catch(Throwable unused_ex) {
        }
    label_26:
        gn.h(gn.a);
        gn.h("                                   鉴权错误信息                                  ");
        gn.h(gn.a);
        gn.g(("SHA1Package:" + s3));
        gn.g(("key:" + s5));
        gn.g(("csid:" + s));
        gn.g(("gsid:" + s1));
        gn.g(("json:" + jSONObject0.toString()));
        gn.h("                                                                               ");
        gn.h(s7);
        gn.h(gn.a);
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream0, byte b, byte[] arr_b) {
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream0, String s) {
    }

    public static boolean a(Context context0, String s) {
    }

    public static boolean a(JSONObject jSONObject0, String s) {
    }

    public static byte[] a(int v, int v1) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static byte[] a(String s) {
    }

    public static gm b() throws gb {
    }

    public static String b(String s) {
    }

    public static String b(Map map0) {
    }

    public static byte[] b(byte[] arr_b) {
    }

    // String Decryptor: 8 succeeded, 0 failed
    public static String c(String s) {
    }

    public static String c(Map map0) {
    }

    public static byte[] c() {
    }

    public static byte[] c(byte[] arr_b) {
    }

    public static String d(String s) {
    }

    static PublicKey d() throws CertificateException, InvalidKeySpecException, NoSuchAlgorithmException, NullPointerException, IOException {
    }

    public static byte[] d(byte[] arr_b) {
    }

    static String e(byte[] arr_b) {
    }

    public static byte[] e(String s) {
        if(s.length() % 2 != 0) {
            s = "0" + s;
        }
        byte[] arr_b = new byte[s.length() / 2];
        for(int v = 0; v < arr_b.length; ++v) {
            arr_b[v] = (byte)Integer.parseInt(s.substring(v * 2, v * 2 + 2), 16);
        }
        return arr_b;
    }

    static String f(byte[] arr_b) {
    }

    public static boolean f(String s) {
    }

    public static String g(byte[] arr_b) {
    }

    static void g(String s) {
    }

    private static void h(String s) {
    }

    private static byte[] h(byte[] arr_b) throws IOException, Throwable {
    }
}

