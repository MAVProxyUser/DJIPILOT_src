package org.bouncycastle.util;

public abstract class Pack {
    public static int bigEndianToInt(byte[] arr_b, int v) {
    }

    public static void bigEndianToInt(byte[] arr_b, int v, int[] arr_v) {
    }

    public static long bigEndianToLong(byte[] arr_b, int v) {
    }

    public static void bigEndianToLong(byte[] arr_b, int v, long[] arr_v) {
    }

    public static short bigEndianToShort(byte[] arr_b, int v) {
    }

    public static void intToBigEndian(int v, byte[] arr_b, int v1) {
    }

    public static void intToBigEndian(int[] arr_v, byte[] arr_b, int v) {
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            Pack.intToBigEndian(arr_v[v1], arr_b, v);
            v += 4;
        }
    }

    public static byte[] intToBigEndian(int v) {
    }

    public static byte[] intToBigEndian(int[] arr_v) {
    }

    public static void intToLittleEndian(int v, byte[] arr_b, int v1) {
    }

    public static void intToLittleEndian(int[] arr_v, byte[] arr_b, int v) {
    }

    public static byte[] intToLittleEndian(int v) {
    }

    public static byte[] intToLittleEndian(int[] arr_v) {
    }

    public static int littleEndianToInt(byte[] arr_b, int v) {
    }

    public static void littleEndianToInt(byte[] arr_b, int v, int[] arr_v) {
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            arr_v[v1] = Pack.littleEndianToInt(arr_b, v);
            v += 4;
        }
    }

    public static void littleEndianToInt(byte[] arr_b, int v, int[] arr_v, int v1, int v2) {
    }

    public static int[] littleEndianToInt(byte[] arr_b, int v, int v1) {
    }

    public static long littleEndianToLong(byte[] arr_b, int v) {
        return (((long)Pack.littleEndianToInt(arr_b, v + 4)) & 0xFFFFFFFFL) << 0x20 | ((long)Pack.littleEndianToInt(arr_b, v)) & 0xFFFFFFFFL;
    }

    public static void littleEndianToLong(byte[] arr_b, int v, long[] arr_v) {
    }

    public static short littleEndianToShort(byte[] arr_b, int v) {
    }

    public static void longToBigEndian(long v, byte[] arr_b, int v1) {
    }

    public static void longToBigEndian(long[] arr_v, byte[] arr_b, int v) {
    }

    public static byte[] longToBigEndian(long v) {
        byte[] arr_b = new byte[8];
        Pack.longToBigEndian(v, arr_b, 0);
        return arr_b;
    }

    public static byte[] longToBigEndian(long[] arr_v) {
    }

    public static void longToLittleEndian(long v, byte[] arr_b, int v1) {
    }

    public static void longToLittleEndian(long[] arr_v, byte[] arr_b, int v) {
    }

    public static byte[] longToLittleEndian(long v) {
    }

    public static byte[] longToLittleEndian(long[] arr_v) {
    }

    public static void shortToLittleEndian(short v, byte[] arr_b, int v1) {
        arr_b[v1] = (byte)v;
        arr_b[v1 + 1] = (byte)(v >>> 8);
    }

    public static byte[] shortToLittleEndian(short v) {
    }
}

