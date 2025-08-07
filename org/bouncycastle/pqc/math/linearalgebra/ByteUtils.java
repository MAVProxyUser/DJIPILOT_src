package org.bouncycastle.pqc.math.linearalgebra;

public final class ByteUtils {
    private static final char[] HEX_CHARS;

    static {
    }

    public static byte[] clone(byte[] arr_b) {
    }

    public static byte[] concatenate(byte[] arr_b, byte[] arr_b1) {
    }

    public static byte[] concatenate(byte[][] arr2_b) {
        int v = arr2_b[0].length;
        byte[] arr_b = new byte[arr2_b.length * v];
        int v2 = 0;
        for(int v1 = 0; v1 < arr2_b.length; ++v1) {
            System.arraycopy(arr2_b[v1], 0, arr_b, v2, v);
            v2 += v;
        }
        return arr_b;
    }

    public static int deepHashCode(byte[] arr_b) {
    }

    public static int deepHashCode(byte[][] arr2_b) {
        int v = 1;
        for(int v1 = 0; v1 < arr2_b.length; ++v1) {
            v = v * 0x1F + ByteUtils.deepHashCode(arr2_b[v1]);
        }
        return v;
    }

    public static int deepHashCode(byte[][][] arr3_b) {
    }

    public static boolean equals(byte[] arr_b, byte[] arr_b1) {
    }

    public static boolean equals(byte[][] arr2_b, byte[][] arr2_b1) {
    }

    public static boolean equals(byte[][][] arr3_b, byte[][][] arr3_b1) {
    }

    public static byte[] fromHexString(String s) {
        char[] arr_c = s.toUpperCase().toCharArray();
        int v2 = 0;
        for(int v1 = 0; v1 < arr_c.length; ++v1) {
            if(arr_c[v1] >= 0x30 && arr_c[v1] <= 57 || arr_c[v1] >= 65 && arr_c[v1] <= 70) {
                ++v2;
            }
        }
        byte[] arr_b = new byte[v2 + 1 >> 1];
        int v3 = v2 & 1;
        for(int v = 0; v < arr_c.length; ++v) {
            if(arr_c[v] >= 0x30 && arr_c[v] <= 57) {
                arr_b[v3 >> 1] = (byte)(arr_b[v3 >> 1] << 4);
                arr_b[v3 >> 1] = (byte)(arr_b[v3 >> 1] | arr_c[v] - 0x30);
                ++v3;
            }
            else if(arr_c[v] >= 65 && arr_c[v] <= 70) {
                arr_b[v3 >> 1] = (byte)(arr_b[v3 >> 1] << 4);
                arr_b[v3 >> 1] = (byte)(arr_b[v3 >> 1] | arr_c[v] - 55);
                ++v3;
            }
        }
        return arr_b;
    }

    public static byte[][] split(byte[] arr_b, int v) throws ArrayIndexOutOfBoundsException {
    }

    public static byte[] subArray(byte[] arr_b, int v) {
    }

    public static byte[] subArray(byte[] arr_b, int v, int v1) {
        int v2 = v1 - v;
        byte[] arr_b1 = new byte[v2];
        System.arraycopy(arr_b, v, arr_b1, 0, v2);
        return arr_b1;
    }

    public static String toBinaryString(byte[] arr_b) {
    }

    public static char[] toCharArray(byte[] arr_b) {
    }

    public static String toHexString(byte[] arr_b) {
    }

    public static String toHexString(byte[] arr_b, String s, String s1) {
    }

    public static byte[] xor(byte[] arr_b, byte[] arr_b1) {
    }
}

