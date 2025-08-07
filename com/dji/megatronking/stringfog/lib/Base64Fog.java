package com.dji.megatronking.stringfog.lib;

import java.util.Map;

public final class Base64Fog {
    public static final String arX;
    private static Map bey;

    private static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, String s) {
        int v = s.length();
        int v1 = 0;
        for(int v2 = 0; v1 < arr_b.length; ++v2) {
            if(v2 >= v) {
                v2 = 0;
            }
            arr_b[v1] = (byte)(arr_b[v1] ^ s.charAt(v2));
            ++v1;
        }
        return arr_b;
    }

    public static String decode(String s) {
    }

    public static String decode(String s, String s1) {
    }

    public static String encode(String s) {
    }

    private static String encode(String s, String s1) {
    }
}

