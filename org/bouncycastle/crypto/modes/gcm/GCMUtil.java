package org.bouncycastle.crypto.modes.gcm;

import org.bouncycastle.util.Pack;

public abstract class GCMUtil {
    private static final int E1;
    private static final long E1L;
    private static final int[] LOOKUP;

    static {
    }

    public static void asBytes(int[] arr_v, byte[] arr_b) {
    }

    public static void asBytes(long[] arr_v, byte[] arr_b) {
    }

    public static byte[] asBytes(int[] arr_v) {
    }

    public static byte[] asBytes(long[] arr_v) {
    }

    public static void asInts(byte[] arr_b, int[] arr_v) {
        Pack.bigEndianToInt(arr_b, 0, arr_v);
    }

    public static int[] asInts(byte[] arr_b) {
    }

    public static void asLongs(byte[] arr_b, long[] arr_v) {
    }

    public static long[] asLongs(byte[] arr_b) {
    }

    private static int[] generateLookup() {
    }

    public static void multiply(byte[] arr_b, byte[] arr_b1) {
    }

    public static void multiply(int[] arr_v, int[] arr_v1) {
        int v = arr_v[0];
        int v1 = arr_v[1];
        int v2 = arr_v[2];
        int v3 = arr_v[3];
        int v4 = 0;
        int v5 = 0;
        int v6 = 0;
        int v7 = 0;
        int v8 = 0;
        while(v8 < 4) {
            int v9 = arr_v1[v8];
            int v10 = v3;
            int v11 = v2;
            int v12 = v1;
            int v13 = v;
            int v14 = v7;
            int v15 = v6;
            int v16 = v5;
            int v17 = v4;
            for(int v18 = 0; v18 < 0x20; ++v18) {
                int v19 = v9 >> 0x1F;
                v9 <<= 1;
                v17 ^= v13 & v19;
                v16 ^= v12 & v19;
                v15 ^= v11 & v19;
                v14 ^= v19 & v10;
                int v20 = v10 << 0x1F >> 8;
                v10 = v10 >>> 1 | v11 << 0x1F;
                v11 = v11 >>> 1 | v12 << 0x1F;
                v12 = v12 >>> 1 | v13 << 0x1F;
                v13 = v13 >>> 1 ^ v20 & 0xE1000000;
            }
            ++v8;
            v4 = v17;
            v5 = v16;
            v6 = v15;
            v7 = v14;
            v = v13;
            v1 = v12;
            v2 = v11;
            v3 = v10;
        }
        arr_v[0] = v4;
        arr_v[1] = v5;
        arr_v[2] = v6;
        arr_v[3] = v7;
    }

    public static void multiply(long[] arr_v, long[] arr_v1) {
    }

    public static void multiplyP(int[] arr_v) {
    }

    public static void multiplyP(int[] arr_v, int[] arr_v1) {
    }

    public static void multiplyP8(int[] arr_v) {
        arr_v[0] ^= GCMUtil.LOOKUP[GCMUtil.shiftRightN(arr_v, 8) >>> 24];
    }

    public static void multiplyP8(int[] arr_v, int[] arr_v1) {
    }

    public static byte[] oneAsBytes() {
    }

    public static int[] oneAsInts() {
        int[] arr_v = new int[4];
        arr_v[0] = 0x80000000;
        return arr_v;
    }

    public static long[] oneAsLongs() {
    }

    static int shiftRight(int[] arr_v) {
    }

    static int shiftRight(int[] arr_v, int[] arr_v1) {
        int v = arr_v[0];
        arr_v1[0] = v >>> 1;
        int v1 = arr_v[1];
        arr_v1[1] = v << 0x1F | v1 >>> 1;
        int v2 = arr_v[2];
        arr_v1[2] = v1 << 0x1F | v2 >>> 1;
        int v3 = arr_v[3];
        arr_v1[3] = v2 << 0x1F | v3 >>> 1;
        return v3 << 0x1F;
    }

    static long shiftRight(long[] arr_v) {
    }

    static long shiftRight(long[] arr_v, long[] arr_v1) {
        long v = arr_v[0];
        arr_v1[0] = v >>> 1;
        long v1 = arr_v[1];
        arr_v1[1] = v << 0x3F | v1 >>> 1;
        return v1 << 0x3F;
    }

    static int shiftRightN(int[] arr_v, int v) {
    }

    static int shiftRightN(int[] arr_v, int v, int[] arr_v1) {
        int v1 = arr_v[0];
        int v2 = 0x20 - v;
        arr_v1[0] = v1 >>> v;
        int v3 = arr_v[1];
        arr_v1[1] = v1 << v2 | v3 >>> v;
        int v4 = arr_v[2];
        arr_v1[2] = v3 << v2 | v4 >>> v;
        int v5 = arr_v[3];
        arr_v1[3] = v5 >>> v | v4 << v2;
        return v5 << v2;
    }

    public static void xor(byte[] arr_b, byte[] arr_b1) {
    }

    public static void xor(byte[] arr_b, byte[] arr_b1, int v, int v1) {
    }

    public static void xor(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
    }

    public static void xor(int[] arr_v, int[] arr_v1) {
    }

    public static void xor(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void xor(long[] arr_v, long[] arr_v1) {
    }

    public static void xor(long[] arr_v, long[] arr_v1, long[] arr_v2) {
        arr_v2[0] = arr_v[0] ^ arr_v1[0];
        arr_v2[1] = arr_v1[1] ^ arr_v[1];
    }
}

