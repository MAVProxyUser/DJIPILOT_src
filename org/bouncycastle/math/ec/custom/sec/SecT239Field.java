package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.raw.Nat256;

public class SecT239Field {
    private static final long M47;
    private static final long M60;

    public static void add(long[] arr_v, long[] arr_v1, long[] arr_v2) {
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
        long[] arr_v3 = new long[4];
        long[] arr_v4 = new long[4];
        SecT239Field.implExpand(arr_v, arr_v3);
        SecT239Field.implExpand(arr_v1, arr_v4);
        SecT239Field.implMulwAcc(arr_v3[0], arr_v4[0], arr_v2, 0);
        SecT239Field.implMulwAcc(arr_v3[1], arr_v4[1], arr_v2, 1);
        SecT239Field.implMulwAcc(arr_v3[2], arr_v4[2], arr_v2, 2);
        SecT239Field.implMulwAcc(arr_v3[3], arr_v4[3], arr_v2, 3);
        for(int v = 5; v > 0; --v) {
            arr_v2[v] ^= arr_v2[v - 1];
        }
        SecT239Field.implMulwAcc(arr_v3[0] ^ arr_v3[1], arr_v4[0] ^ arr_v4[1], arr_v2, 1);
        SecT239Field.implMulwAcc(arr_v3[2] ^ arr_v3[3], arr_v4[2] ^ arr_v4[3], arr_v2, 3);
        for(int v1 = 7; v1 > 1; --v1) {
            arr_v2[v1] ^= arr_v2[v1 - 2];
        }
        long v2 = arr_v3[0] ^ arr_v3[2];
        long v3 = arr_v3[1] ^ arr_v3[3];
        long v4 = arr_v4[0] ^ arr_v4[2];
        long v5 = arr_v4[1] ^ arr_v4[3];
        SecT239Field.implMulwAcc(v2 ^ v3, v4 ^ v5, arr_v2, 3);
        long[] arr_v5 = new long[3];
        SecT239Field.implMulwAcc(v2, v4, arr_v5, 0);
        SecT239Field.implMulwAcc(v3, v5, arr_v5, 1);
        long v6 = arr_v5[0];
        long v7 = arr_v5[1];
        long v8 = arr_v5[2];
        arr_v2[2] ^= v6;
        arr_v2[3] ^= v6 ^ v7;
        arr_v2[4] ^= v8 ^ v7;
        arr_v2[5] ^= v8;
        SecT239Field.implCompactExt(arr_v2);
    }

    protected static void implMulwAcc(long v, long v1, long[] arr_v, int v2) {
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

    public static void reduce17(long[] arr_v, int v) {
        int v1 = v + 3;
        long v2 = arr_v[v1];
        long v3 = v2 >>> 0x2F;
        arr_v[v] ^= v3;
        int v4 = v + 2;
        arr_v[v4] ^= v3 << 30;
        arr_v[v1] = v2 & 0x7FFFFFFFFFFFL;
    }

    public static void sqrt(long[] arr_v, long[] arr_v1) {
    }

    public static void square(long[] arr_v, long[] arr_v1) {
        long[] arr_v2 = Nat256.createExt64();
        SecT239Field.implSquare(arr_v, arr_v2);
        SecT239Field.reduce(arr_v2, arr_v1);
    }

    public static void squareAddToExt(long[] arr_v, long[] arr_v1) {
    }

    public static void squareN(long[] arr_v, int v, long[] arr_v1) {
    }

    public static int trace(long[] arr_v) {
    }
}

