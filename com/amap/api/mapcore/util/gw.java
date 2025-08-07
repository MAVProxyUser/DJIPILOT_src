package com.amap.api.mapcore.util;

import java.security.SecureRandom;
import javax.crypto.KeyGenerator;

public final class gw {
    private static byte[] a;
    private static String[] b;
    private static int[] c;

    static {
    }

    public static String a() {
        SecureRandom secureRandom0 = new SecureRandom();
        try {
            KeyGenerator keyGenerator0 = KeyGenerator.getInstance(gn.c("EQUVT"));
            keyGenerator0.init(0x80, secureRandom0);
            return gr.a(keyGenerator0.generateKey().getEncoded());
        }
        catch(Throwable unused_ex) {
            return null;
        }
    }

    private static String a(int v) {
    }

    private static String a(int v, int v1) {
    }

    public static String a(String s) {
        return gk.b(s);
    }

    private static String a(int[] arr_v) {
    }

    public static byte[] a(byte[] arr_b) {
    }

    private static int b(int v, int v1) {
    }

    public static int b(byte[] arr_b) {
    }

    private static String b(int v) {
    }

    public static String b(String s) {
    }

    private static byte[] b() {
    }

    private static int c(int v) {
    }

    private static int[] c() {
        int[] arr_v = gw.c;
        if(arr_v != null) {
            return arr_v;
        }
        int[] arr_v1 = new int[8];
        for(int v = 0; true; ++v) {
            String[] arr_s = gw.b;
            if(v >= arr_s.length) {
                return arr_v1;
            }
            arr_v1[v] = gw.b(gh.b(arr_s[v]));
        }
        return arr_v1;
    }
}

