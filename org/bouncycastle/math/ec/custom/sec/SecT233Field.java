package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.raw.Nat256;

public class SecT233Field {
    private static final long M41;
    private static final long M59;

    public static void add(long[] arr_v, long[] arr_v1, long[] arr_v2) {
        arr_v2[0] = arr_v[0] ^ arr_v1[0];
        arr_v2[1] = arr_v[1] ^ arr_v1[1];
        arr_v2[2] = arr_v[2] ^ arr_v1[2];
        arr_v2[3] = arr_v1[3] ^ arr_v[3];
    }

    public static void addExt(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void addOne(long[] arr_v, long[] arr_v1) {
        arr_v1[0] = arr_v[0] ^ 1L;
        arr_v1[1] = arr_v[1];
        arr_v1[2] = arr_v[2];
        arr_v1[3] = arr_v[3];
    }

    public static long[] fromBigInteger(BigInteger bigInteger0) {
        long[] arr_v = Nat256.fromBigInteger64(bigInteger0);
        SecT233Field.reduce23(arr_v, 0);
        return arr_v;
    }

    protected static void implCompactExt(long[] arr_v) {
    }

    protected static void implExpand(long[] arr_v, long[] arr_v1) {
    }

    protected static void implMultiply(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    protected static void implMulwAcc(long v, long v1, long[] arr_v, int v2) {
        long[] arr_v1 = new long[8];
        arr_v1[1] = v1;
        arr_v1[2] = arr_v1[1] << 1;
        arr_v1[3] = arr_v1[2] ^ v1;
        arr_v1[4] = arr_v1[2] << 1;
        arr_v1[5] = arr_v1[4] ^ v1;
        arr_v1[6] = arr_v1[3] << 1;
        arr_v1[7] = arr_v1[6] ^ v1;
        long v3 = arr_v1[((int)v) >>> 3 & 7] << 3 ^ arr_v1[((int)v) & 7];
        long v4 = 0L;
        int v5 = 54;
        do {
            int v6 = (int)(v >>> v5);
            long v7 = arr_v1[v6 >>> 3 & 7] << 3 ^ arr_v1[v6 & 7];
            v3 ^= v7 << v5;
            v4 ^= v7 >>> -v5;
            v5 += -6;
        }
        while(v5 > 0);
        arr_v[v2] ^= 0x7FFFFFFFFFFFFFFL & v3;
        arr_v[v2 + 1] ^= v3 >>> 59 ^ v4 << 5;
    }

    protected static void implSquare(long[] arr_v, long[] arr_v1) {
    }

    public static void invert(long[] arr_v, long[] arr_v1) {
    }

    public static void multiply(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void multiplyAddToExt(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void reduce(long[] arr_v, long[] arr_v1) {
    }

    public static void reduce23(long[] arr_v, int v) {
    }

    public static void sqrt(long[] arr_v, long[] arr_v1) {
    }

    public static void square(long[] arr_v, long[] arr_v1) {
    }

    public static void squareAddToExt(long[] arr_v, long[] arr_v1) {
        long[] arr_v2 = Nat256.createExt64();
        SecT233Field.implSquare(arr_v, arr_v2);
        SecT233Field.addExt(arr_v1, arr_v2, arr_v1);
    }

    public static void squareN(long[] arr_v, int v, long[] arr_v1) {
    }

    public static int trace(long[] arr_v) {
    }
}

