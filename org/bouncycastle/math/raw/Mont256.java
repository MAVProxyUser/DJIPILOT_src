package org.bouncycastle.math.raw;

public abstract class Mont256 {
    private static final long M;

    public static int inverse32(int v) {
    }

    public static void multAdd(int[] arr_v, int[] arr_v1, int[] arr_v2, int[] arr_v3, int v) {
    }

    public static void multAddXF(int[] arr_v, int[] arr_v1, int[] arr_v2, int[] arr_v3) {
    }

    public static void reduce(int[] arr_v, int[] arr_v1, int v) {
        for(int v1 = 0; v1 < 8; ++v1) {
            long v2 = ((long)(arr_v[0] * v)) & 0xFFFFFFFFL;
            long v3 = (((long)arr_v1[0]) & 0xFFFFFFFFL) * v2 + (((long)arr_v[0]) & 0xFFFFFFFFL) >>> 0x20;
            int v4 = 1;
            while(v4 < 8) {
                long v5 = v3 + ((((long)arr_v1[v4]) & 0xFFFFFFFFL) * v2 + (((long)arr_v[v4]) & 0xFFFFFFFFL));
                arr_v[v4 - 1] = (int)v5;
                v3 = v5 >>> 0x20;
                ++v4;
                v1 = v1;
            }
            arr_v[7] = (int)v3;
        }
        if(Nat256.gte(arr_v, arr_v1)) {
            Nat256.sub(arr_v, arr_v1, arr_v);
        }
    }

    public static void reduceXF(int[] arr_v, int[] arr_v1) {
    }
}

