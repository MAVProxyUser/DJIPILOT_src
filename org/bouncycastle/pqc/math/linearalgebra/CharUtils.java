package org.bouncycastle.pqc.math.linearalgebra;

public final class CharUtils {
    public static char[] clone(char[] arr_c) {
    }

    public static boolean equals(char[] arr_c, char[] arr_c1) {
    }

    public static byte[] toByteArray(char[] arr_c) {
        byte[] arr_b = new byte[arr_c.length];
        for(int v = arr_c.length - 1; v >= 0; --v) {
            arr_b[v] = (byte)arr_c[v];
        }
        return arr_b;
    }

    public static byte[] toByteArrayForPBE(char[] arr_c) {
    }
}

