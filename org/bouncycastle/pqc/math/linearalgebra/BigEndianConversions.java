package org.bouncycastle.pqc.math.linearalgebra;

public final class BigEndianConversions {
    public static void I2OSP(int v, byte[] arr_b, int v1) {
    }

    public static void I2OSP(int v, byte[] arr_b, int v1, int v2) {
    }

    public static void I2OSP(long v, byte[] arr_b, int v1) {
    }

    public static byte[] I2OSP(int v) {
    }

    public static byte[] I2OSP(int v, int v1) throws ArithmeticException {
    }

    public static byte[] I2OSP(long v) {
    }

    public static int OS2IP(byte[] arr_b) {
    }

    public static int OS2IP(byte[] arr_b, int v) {
    }

    public static int OS2IP(byte[] arr_b, int v, int v1) {
    }

    public static long OS2LIP(byte[] arr_b, int v) {
        int v1 = v + 1;
        int v2 = v1 + 1;
        int v3 = v2 + 1;
        int v4 = v3 + 1;
        int v5 = v4 + 1;
        int v6 = v5 + 1;
        return ((long)(arr_b[v6 + 1] & 0xFF)) | ((((long)arr_b[v]) & 0xFFL) << 56 | (((long)arr_b[v1]) & 0xFFL) << 0x30 | (((long)arr_b[v2]) & 0xFFL) << 40 | (((long)arr_b[v3]) & 0xFFL) << 0x20 | (0xFFL & ((long)arr_b[v4])) << 24 | ((long)((arr_b[v5] & 0xFF) << 16)) | ((long)((arr_b[v6] & 0xFF) << 8)));
    }

    public static byte[] toByteArray(int[] arr_v) {
        byte[] arr_b = new byte[arr_v.length << 2];
        for(int v = 0; v < arr_v.length; ++v) {
            BigEndianConversions.I2OSP(arr_v[v], arr_b, v << 2);
        }
        return arr_b;
    }

    public static byte[] toByteArray(int[] arr_v, int v) {
        byte[] arr_b = new byte[v];
        int v1 = 0;
        int v2;
        for(v2 = 0; v1 <= arr_v.length - 2; v2 += 4) {
            BigEndianConversions.I2OSP(arr_v[v1], arr_b, v2);
            ++v1;
        }
        BigEndianConversions.I2OSP(arr_v[arr_v.length - 1], arr_b, v2, v - v2);
        return arr_b;
    }

    public static int[] toIntArray(byte[] arr_b) {
    }
}

