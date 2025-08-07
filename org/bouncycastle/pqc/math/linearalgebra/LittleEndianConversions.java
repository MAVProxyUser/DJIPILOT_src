package org.bouncycastle.pqc.math.linearalgebra;

public final class LittleEndianConversions {
    public static void I2OSP(int v, byte[] arr_b, int v1) {
    }

    public static void I2OSP(int v, byte[] arr_b, int v1, int v2) {
    }

    public static void I2OSP(long v, byte[] arr_b, int v1) {
    }

    public static byte[] I2OSP(int v) {
    }

    public static byte[] I2OSP(long v) {
    }

    public static int OS2IP(byte[] arr_b) {
    }

    public static int OS2IP(byte[] arr_b, int v) {
    }

    public static int OS2IP(byte[] arr_b, int v, int v1) {
        int v2 = v1 - 1;
        int v3 = 0;
        while(v2 >= 0) {
            v3 |= (arr_b[v + v2] & 0xFF) << v2 * 8;
            --v2;
        }
        return v3;
    }

    public static long OS2LIP(byte[] arr_b, int v) {
    }

    public static byte[] toByteArray(int[] arr_v, int v) {
    }

    public static int[] toIntArray(byte[] arr_b) {
    }
}

