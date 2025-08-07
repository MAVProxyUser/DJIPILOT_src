package com.amap.api.services.a;

public class bz {
    private static int a;

    static {
    }

    public static byte[] a(byte[] arr_b, byte[] arr_b1) {
    }

    private static byte[] a(int[] arr_v, boolean z) {
        int v1;
        int v = arr_v.length << 2;
        if(z) {
            v1 = arr_v[arr_v.length - 1];
            if(v1 > v) {
                return null;
            }
        }
        else {
            v1 = v;
        }
        byte[] arr_b = new byte[v1];
        for(int v2 = 0; v2 < v1; ++v2) {
            arr_b[v2] = (byte)(arr_v[v2 >>> 2] >>> ((v2 & 3) << 3) & 0xFF);
        }
        return arr_b;
    }

    private static int[] a(byte[] arr_b, boolean z) {
    }

    public static int[] a(int[] arr_v, int[] arr_v1) {
        int v = arr_v.length - 1;
        if(v < 1) {
            return arr_v;
        }
        if(arr_v1.length < 4) {
            int[] arr_v2 = new int[4];
            System.arraycopy(arr_v1, 0, arr_v2, 0, arr_v1.length);
            arr_v1 = arr_v2;
        }
        int v1 = arr_v[v];
        int v2 = arr_v[0];
        int v3 = 52 / (v + 1) + 6;
        int v4 = v1;
        int v5 = 0;
        while(v3 > 0) {
            v5 += -1640531527;
            int v6 = v5 >>> 2 & 3;
            int v7 = v4;
            int v8;
            for(v8 = 0; v8 < v; ++v8) {
                int v9 = arr_v[v8 + 1];
                v7 = ((v7 >>> 5 ^ v9 << 2) + (v9 >>> 3 ^ v7 << 4) ^ (v9 ^ v5) + (v7 ^ arr_v1[v8 & 3 ^ v6])) + arr_v[v8];
                arr_v[v8] = v7;
            }
            int v10 = arr_v[0];
            v4 = arr_v[v] + ((v7 >>> 5 ^ v10 << 2) + (v10 >>> 3 ^ v7 << 4) ^ (v10 ^ v5) + (arr_v1[v6 ^ v8 & 3] ^ v7));
            arr_v[v] = v4;
            --v3;
        }
        return arr_v;
    }
}

