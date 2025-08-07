package org.bouncycastle.crypto.util;

public abstract class Pack {
    public static int bigEndianToInt(byte[] arr_b, int v) {
        int v1 = v + 1;
        int v2 = v1 + 1;
        return arr_b[v2 + 1] & 0xFF | (arr_b[v] << 24 | (arr_b[v1] & 0xFF) << 16 | (arr_b[v2] & 0xFF) << 8);
    }

    public static void bigEndianToInt(byte[] arr_b, int v, int[] arr_v) {
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            arr_v[v1] = Pack.bigEndianToInt(arr_b, v);
            v += 4;
        }
    }

    public static long bigEndianToLong(byte[] arr_b, int v) {
    }

    public static void bigEndianToLong(byte[] arr_b, int v, long[] arr_v) {
    }

    public static void intToBigEndian(int v, byte[] arr_b, int v1) {
    }

    public static void intToBigEndian(int[] arr_v, byte[] arr_b, int v) {
    }

    public static byte[] intToBigEndian(int v) {
    }

    public static byte[] intToBigEndian(int[] arr_v) {
        byte[] arr_b = new byte[arr_v.length * 4];
        Pack.intToBigEndian(arr_v, arr_b, 0);
        return arr_b;
    }

    public static void intToLittleEndian(int v, byte[] arr_b, int v1) {
    }

    public static void intToLittleEndian(int[] arr_v, byte[] arr_b, int v) {
    }

    public static byte[] intToLittleEndian(int v) {
        byte[] arr_b = new byte[4];
        Pack.intToLittleEndian(v, arr_b, 0);
        return arr_b;
    }

    public static byte[] intToLittleEndian(int[] arr_v) {
        byte[] arr_b = new byte[arr_v.length * 4];
        Pack.intToLittleEndian(arr_v, arr_b, 0);
        return arr_b;
    }

    public static int littleEndianToInt(byte[] arr_b, int v) {
        int v1 = v + 1;
        int v2 = v1 + 1;
        return arr_b[v2 + 1] << 24 | (arr_b[v] & 0xFF | (arr_b[v1] & 0xFF) << 8 | (arr_b[v2] & 0xFF) << 16);
    }

    public static void littleEndianToInt(byte[] arr_b, int v, int[] arr_v) {
    }

    public static void littleEndianToInt(byte[] arr_b, int v, int[] arr_v, int v1, int v2) {
    }

    public static long littleEndianToLong(byte[] arr_b, int v) {
    }

    public static void littleEndianToLong(byte[] arr_b, int v, long[] arr_v) {
    }

    public static void longToBigEndian(long v, byte[] arr_b, int v1) {
    }

    public static void longToBigEndian(long[] arr_v, byte[] arr_b, int v) {
    }

    public static byte[] longToBigEndian(long v) {
    }

    public static byte[] longToBigEndian(long[] arr_v) {
    }

    public static void longToLittleEndian(long v, byte[] arr_b, int v1) {
    }

    public static void longToLittleEndian(long[] arr_v, byte[] arr_b, int v) {
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            Pack.longToLittleEndian(arr_v[v1], arr_b, v);
            v += 8;
        }
    }

    public static byte[] longToLittleEndian(long v) {
    }

    public static byte[] longToLittleEndian(long[] arr_v) {
    }
}

