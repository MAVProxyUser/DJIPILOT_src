package org.bouncycastle.pqc.math.linearalgebra;

import java.math.BigInteger;

public final class BigIntUtils {
    public static boolean equals(BigInteger[] arr_bigInteger, BigInteger[] arr_bigInteger1) {
    }

    public static void fill(BigInteger[] arr_bigInteger, BigInteger bigInteger0) {
    }

    public static BigInteger[] subArray(BigInteger[] arr_bigInteger, int v, int v1) {
    }

    public static int[] toIntArray(BigInteger[] arr_bigInteger) {
    }

    public static int[] toIntArrayModQ(int v, BigInteger[] arr_bigInteger) {
        BigInteger bigInteger0 = BigInteger.valueOf(v);
        int[] arr_v = new int[arr_bigInteger.length];
        for(int v1 = 0; v1 < arr_bigInteger.length; ++v1) {
            arr_v[v1] = arr_bigInteger[v1].mod(bigInteger0).intValue();
        }
        return arr_v;
    }

    public static byte[] toMinimalByteArray(BigInteger bigInteger0) {
    }
}

