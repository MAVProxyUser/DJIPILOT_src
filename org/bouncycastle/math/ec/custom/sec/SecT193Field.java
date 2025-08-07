package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.raw.Interleave;
import org.bouncycastle.math.raw.Nat256;

public class SecT193Field {
    private static final long M01;
    private static final long M49;

    public static void add(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void addExt(long[] arr_v, long[] arr_v1, long[] arr_v2) {
        arr_v2[0] = arr_v[0] ^ arr_v1[0];
        arr_v2[1] = arr_v[1] ^ arr_v1[1];
        arr_v2[2] = arr_v[2] ^ arr_v1[2];
        arr_v2[3] = arr_v[3] ^ arr_v1[3];
        arr_v2[4] = arr_v[4] ^ arr_v1[4];
        arr_v2[5] = arr_v[5] ^ arr_v1[5];
        arr_v2[6] = arr_v1[6] ^ arr_v[6];
    }

    public static void addOne(long[] arr_v, long[] arr_v1) {
    }

    public static long[] fromBigInteger(BigInteger bigInteger0) {
    }

    protected static void implCompactExt(long[] arr_v) {
        long v = arr_v[0];
        long v1 = arr_v[1];
        long v2 = arr_v[2];
        long v3 = arr_v[3];
        long v4 = arr_v[4];
        long v5 = arr_v[5];
        long v6 = arr_v[6];
        long v7 = arr_v[7];
        arr_v[0] = v ^ v1 << 49;
        arr_v[1] = v1 >>> 15 ^ v2 << 34;
        arr_v[2] = v2 >>> 30 ^ v3 << 19;
        arr_v[3] = v3 >>> 45 ^ v4 << 4 ^ v5 << 53;
        arr_v[4] = v4 >>> 60 ^ v6 << 38 ^ v5 >>> 11;
        arr_v[5] = v6 >>> 26 ^ v7 << 23;
        arr_v[6] = v7 >>> 41;
        arr_v[7] = 0L;
    }

    protected static void implExpand(long[] arr_v, long[] arr_v1) {
    }

    protected static void implMultiply(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    protected static void implMulwAcc(long v, long v1, long[] arr_v, int v2) {
    }

    protected static void implSquare(long[] arr_v, long[] arr_v1) {
        Interleave.expand64To128(arr_v[0], arr_v1, 0);
        Interleave.expand64To128(arr_v[1], arr_v1, 2);
        Interleave.expand64To128(arr_v[2], arr_v1, 4);
        arr_v1[6] = arr_v[3] & 1L;
    }

    public static void invert(long[] arr_v, long[] arr_v1) {
    }

    public static void multiply(long[] arr_v, long[] arr_v1, long[] arr_v2) {
        long[] arr_v3 = Nat256.createExt64();
        SecT193Field.implMultiply(arr_v, arr_v1, arr_v3);
        SecT193Field.reduce(arr_v3, arr_v2);
    }

    public static void multiplyAddToExt(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void reduce(long[] arr_v, long[] arr_v1) {
    }

    public static void reduce63(long[] arr_v, int v) {
    }

    public static void sqrt(long[] arr_v, long[] arr_v1) {
        long v = Interleave.unshuffle(arr_v[0]);
        long v1 = Interleave.unshuffle(arr_v[1]);
        long v2 = v >>> 0x20 | v1 & 0xFFFFFFFF00000000L;
        long v3 = Interleave.unshuffle(arr_v[2]);
        long v4 = v3 & 0xFFFFFFFFL ^ arr_v[3] << 0x20;
        long v5 = v3 >>> 0x20;
        arr_v1[0] = (v & 0xFFFFFFFFL | v1 << 0x20) ^ v2 << 8;
        arr_v1[1] = v4 ^ v5 << 8 ^ v2 >>> 56 ^ v2 << 33;
        arr_v1[2] = v2 >>> 0x1F ^ (v5 >>> 56 ^ v5 << 33);
        arr_v1[3] = v5 >>> 0x1F;
    }

    public static void square(long[] arr_v, long[] arr_v1) {
    }

    public static void squareAddToExt(long[] arr_v, long[] arr_v1) {
        long[] arr_v2 = Nat256.createExt64();
        SecT193Field.implSquare(arr_v, arr_v2);
        SecT193Field.addExt(arr_v1, arr_v2, arr_v1);
    }

    public static void squareN(long[] arr_v, int v, long[] arr_v1) {
    }

    public static int trace(long[] arr_v) {
    }
}

