package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.raw.Nat128;

public class SecT113Field {
    private static final long M49;
    private static final long M57;

    public static void add(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void addExt(long[] arr_v, long[] arr_v1, long[] arr_v2) {
        arr_v2[0] = arr_v[0] ^ arr_v1[0];
        arr_v2[1] = arr_v[1] ^ arr_v1[1];
        arr_v2[2] = arr_v[2] ^ arr_v1[2];
        arr_v2[3] = arr_v1[3] ^ arr_v[3];
    }

    public static void addOne(long[] arr_v, long[] arr_v1) {
        arr_v1[0] = arr_v[0] ^ 1L;
        arr_v1[1] = arr_v[1];
    }

    public static long[] fromBigInteger(BigInteger bigInteger0) {
        long[] arr_v = Nat128.fromBigInteger64(bigInteger0);
        SecT113Field.reduce15(arr_v, 0);
        return arr_v;
    }

    protected static void implMultiply(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    protected static void implMulw(long v, long v1, long[] arr_v, int v2) {
    }

    protected static void implSquare(long[] arr_v, long[] arr_v1) {
    }

    public static void invert(long[] arr_v, long[] arr_v1) {
    }

    public static void multiply(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void multiplyAddToExt(long[] arr_v, long[] arr_v1, long[] arr_v2) {
        long[] arr_v3 = Nat128.createExt64();
        SecT113Field.implMultiply(arr_v, arr_v1, arr_v3);
        SecT113Field.addExt(arr_v2, arr_v3, arr_v2);
    }

    public static void reduce(long[] arr_v, long[] arr_v1) {
    }

    public static void reduce15(long[] arr_v, int v) {
    }

    public static void sqrt(long[] arr_v, long[] arr_v1) {
    }

    public static void square(long[] arr_v, long[] arr_v1) {
    }

    public static void squareAddToExt(long[] arr_v, long[] arr_v1) {
    }

    public static void squareN(long[] arr_v, int v, long[] arr_v1) {
    }

    public static int trace(long[] arr_v) {
    }
}

