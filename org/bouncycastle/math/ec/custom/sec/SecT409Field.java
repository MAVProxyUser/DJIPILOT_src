package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.raw.Nat448;

public class SecT409Field {
    private static final long M25;
    private static final long M59;

    public static void add(long[] arr_v, long[] arr_v1, long[] arr_v2) {
        arr_v2[0] = arr_v[0] ^ arr_v1[0];
        arr_v2[1] = arr_v[1] ^ arr_v1[1];
        arr_v2[2] = arr_v[2] ^ arr_v1[2];
        arr_v2[3] = arr_v[3] ^ arr_v1[3];
        arr_v2[4] = arr_v[4] ^ arr_v1[4];
        arr_v2[5] = arr_v[5] ^ arr_v1[5];
        arr_v2[6] = arr_v1[6] ^ arr_v[6];
    }

    public static void addExt(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void addOne(long[] arr_v, long[] arr_v1) {
    }

    public static long[] fromBigInteger(BigInteger bigInteger0) {
    }

    protected static void implCompactExt(long[] arr_v) {
    }

    protected static void implExpand(long[] arr_v, long[] arr_v1) {
    }

    protected static void implMultiply(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    protected static void implMulwAcc(long[] arr_v, long v, long[] arr_v1, int v1) {
    }

    protected static void implSquare(long[] arr_v, long[] arr_v1) {
    }

    public static void invert(long[] arr_v, long[] arr_v1) {
        if(!Nat448.isZero64(arr_v)) {
            long[] arr_v2 = Nat448.create64();
            long[] arr_v3 = Nat448.create64();
            long[] arr_v4 = Nat448.create64();
            SecT409Field.square(arr_v, arr_v2);
            SecT409Field.squareN(arr_v2, 1, arr_v3);
            SecT409Field.multiply(arr_v2, arr_v3, arr_v2);
            SecT409Field.squareN(arr_v3, 1, arr_v3);
            SecT409Field.multiply(arr_v2, arr_v3, arr_v2);
            SecT409Field.squareN(arr_v2, 3, arr_v3);
            SecT409Field.multiply(arr_v2, arr_v3, arr_v2);
            SecT409Field.squareN(arr_v2, 6, arr_v3);
            SecT409Field.multiply(arr_v2, arr_v3, arr_v2);
            SecT409Field.squareN(arr_v2, 12, arr_v3);
            SecT409Field.multiply(arr_v2, arr_v3, arr_v4);
            SecT409Field.squareN(arr_v4, 24, arr_v2);
            SecT409Field.squareN(arr_v2, 24, arr_v3);
            SecT409Field.multiply(arr_v2, arr_v3, arr_v2);
            SecT409Field.squareN(arr_v2, 0x30, arr_v3);
            SecT409Field.multiply(arr_v2, arr_v3, arr_v2);
            SecT409Field.squareN(arr_v2, 0x60, arr_v3);
            SecT409Field.multiply(arr_v2, arr_v3, arr_v2);
            SecT409Field.squareN(arr_v2, 0xC0, arr_v3);
            SecT409Field.multiply(arr_v2, arr_v3, arr_v2);
            SecT409Field.multiply(arr_v2, arr_v4, arr_v1);
            return;
        }
        throw new IllegalStateException();
    }

    public static void multiply(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void multiplyAddToExt(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void reduce(long[] arr_v, long[] arr_v1) {
    }

    public static void reduce39(long[] arr_v, int v) {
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
        return ((int)arr_v[0]) & 1;
    }
}

