package com.amap.api.services.a;

public class ap {
    private static int a;

    static {
    }

    public static byte[] a(byte[] arr_b, byte[] arr_b1) {
    }

    private static byte[] a(int[] arr_v, boolean z) {
    }

    private static int[] a(byte[] arr_b, boolean z) {
        int[] arr_v = new int[arr_b.length >>> 2];
        for(int v = 0; v < arr_b.length; ++v) {
            arr_v[v >>> 2] |= (arr_b[v] & 0xFF) << ((v & 3) << 3);
        }
        return arr_v;
    }

    public static int[] a(int[] arr_v, int[] arr_v1) {
    }
}

