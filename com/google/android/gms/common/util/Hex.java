package com.google.android.gms.common.util;

public class Hex {
    private static final char[] zzgy;
    private static final char[] zzgz;

    static {
    }

    public static String bytesToStringLowercase(byte[] arr_b) {
        char[] arr_c = new char[arr_b.length << 1];
        int v1 = 0;
        for(int v = 0; v < arr_b.length; ++v) {
            int v2 = arr_b[v] & 0xFF;
            int v3 = v1 + 1;
            arr_c[v1] = Hex.zzgz[v2 >>> 4];
            v1 = v3 + 1;
            arr_c[v3] = Hex.zzgz[v2 & 15];
        }
        return new String(arr_c);
    }

    public static String bytesToStringUppercase(byte[] arr_b) {
        return Hex.bytesToStringUppercase(arr_b, false);
    }

    public static String bytesToStringUppercase(byte[] arr_b, boolean z) {
    }

    public static byte[] stringToBytes(String s) throws IllegalArgumentException {
    }
}

