package org.bouncycastle.math.raw;

import java.math.BigInteger;

public abstract class Nat192 {
    private static final long M;

    public static int add(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int addBothTo(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int addTo(int[] arr_v, int v, int[] arr_v1, int v1, int v2) {
    }

    public static int addTo(int[] arr_v, int[] arr_v1) {
    }

    public static int addToEachOther(int[] arr_v, int v, int[] arr_v1, int v1) {
    }

    public static void copy(int[] arr_v, int[] arr_v1) {
    }

    public static void copy64(long[] arr_v, long[] arr_v1) {
    }

    public static int[] create() {
    }

    public static long[] create64() {
    }

    public static int[] createExt() {
    }

    public static long[] createExt64() {
        return new long[6];
    }

    public static boolean diff(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
    }

    public static boolean eq(int[] arr_v, int[] arr_v1) {
    }

    public static boolean eq64(long[] arr_v, long[] arr_v1) {
        for(int v = 2; v >= 0; --v) {
            if(arr_v[v] != arr_v1[v]) {
                return false;
            }
        }
        return true;
    }

    public static int[] fromBigInteger(BigInteger bigInteger0) {
    }

    public static long[] fromBigInteger64(BigInteger bigInteger0) {
        if(bigInteger0.signum() >= 0 && bigInteger0.bitLength() <= 0xC0) {
            long[] arr_v = Nat192.create64();
            for(int v = 0; bigInteger0.signum() != 0; ++v) {
                arr_v[v] = bigInteger0.longValue();
                bigInteger0 = bigInteger0.shiftRight(0x40);
            }
            return arr_v;
        }
        throw new IllegalArgumentException();
    }

    public static int getBit(int[] arr_v, int v) {
    }

    public static boolean gte(int[] arr_v, int v, int[] arr_v1, int v1) {
    }

    public static boolean gte(int[] arr_v, int[] arr_v1) {
    }

    public static boolean isOne(int[] arr_v) {
    }

    public static boolean isOne64(long[] arr_v) {
    }

    public static boolean isZero(int[] arr_v) {
    }

    public static boolean isZero64(long[] arr_v) {
    }

    public static void mul(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
    }

    public static void mul(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static long mul33Add(int v, int[] arr_v, int v1, int[] arr_v1, int v2, int[] arr_v2, int v3) {
        long v4 = ((long)v) & 0xFFFFFFFFL;
        long v5 = ((long)arr_v[v1]) & 0xFFFFFFFFL;
        long v6 = v4 * v5 + (((long)arr_v1[v2]) & 0xFFFFFFFFL);
        arr_v2[v3] = (int)v6;
        long v7 = ((long)arr_v[v1 + 1]) & 0xFFFFFFFFL;
        long v8 = (v6 >>> 0x20) + (v4 * v7 + v5 + (((long)arr_v1[v2 + 1]) & 0xFFFFFFFFL));
        arr_v2[v3 + 1] = (int)v8;
        long v9 = ((long)arr_v[v1 + 2]) & 0xFFFFFFFFL;
        long v10 = (v8 >>> 0x20) + (v4 * v9 + v7 + (((long)arr_v1[v2 + 2]) & 0xFFFFFFFFL));
        arr_v2[v3 + 2] = (int)v10;
        long v11 = ((long)arr_v[v1 + 3]) & 0xFFFFFFFFL;
        long v12 = (v10 >>> 0x20) + (v4 * v11 + v9 + (((long)arr_v1[v2 + 3]) & 0xFFFFFFFFL));
        arr_v2[v3 + 3] = (int)v12;
        long v13 = ((long)arr_v[v1 + 4]) & 0xFFFFFFFFL;
        long v14 = (v12 >>> 0x20) + (v4 * v13 + v11 + (((long)arr_v1[v2 + 4]) & 0xFFFFFFFFL));
        arr_v2[v3 + 4] = (int)v14;
        long v15 = ((long)arr_v[v1 + 5]) & 0xFFFFFFFFL;
        long v16 = (v14 >>> 0x20) + (v4 * v15 + v13 + (0xFFFFFFFFL & ((long)arr_v1[v2 + 5])));
        arr_v2[v3 + 5] = (int)v16;
        return (v16 >>> 0x20) + v15;
    }

    public static int mul33DWordAdd(int v, long v1, int[] arr_v, int v2) {
    }

    public static int mul33WordAdd(int v, int v1, int[] arr_v, int v2) {
    }

    public static int mulAddTo(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
        long v3 = ((long)arr_v1[v1]) & 0xFFFFFFFFL;
        long v4 = ((long)arr_v1[v1 + 1]) & 0xFFFFFFFFL;
        long v5 = ((long)arr_v1[v1 + 2]) & 0xFFFFFFFFL;
        long v6 = ((long)arr_v1[v1 + 3]) & 0xFFFFFFFFL;
        long v7 = ((long)arr_v1[v1 + 4]) & 0xFFFFFFFFL;
        long v8 = ((long)arr_v1[v1 + 5]) & 0xFFFFFFFFL;
        int v9 = v2;
        long v10 = 0L;
        int v11 = 0;
        while(v11 < 6) {
            long v12 = ((long)arr_v[v + v11]) & 0xFFFFFFFFL;
            long v13 = v12 * v3 + (((long)arr_v2[v9]) & 0xFFFFFFFFL);
            arr_v2[v9] = (int)v13;
            long v14 = (v13 >>> 0x20) + (v12 * v4 + (((long)arr_v2[v9 + 1]) & 0xFFFFFFFFL));
            arr_v2[v9 + 1] = (int)v14;
            long v15 = (v14 >>> 0x20) + (v12 * v5 + (((long)arr_v2[v9 + 2]) & 0xFFFFFFFFL));
            arr_v2[v9 + 2] = (int)v15;
            long v16 = (v15 >>> 0x20) + (v12 * v6 + (((long)arr_v2[v9 + 3]) & 0xFFFFFFFFL));
            arr_v2[v9 + 3] = (int)v16;
            long v17 = (v16 >>> 0x20) + (v12 * v7 + (((long)arr_v2[v9 + 4]) & 0xFFFFFFFFL));
            arr_v2[v9 + 4] = (int)v17;
            long v18 = (v17 >>> 0x20) + (v12 * v8 + (((long)arr_v2[v9 + 5]) & 0xFFFFFFFFL));
            arr_v2[v9 + 5] = (int)v18;
            long v19 = (v18 >>> 0x20) + (v10 + (((long)arr_v2[v9 + 6]) & 0xFFFFFFFFL));
            arr_v2[v9 + 6] = (int)v19;
            v10 = v19 >>> 0x20;
            ++v11;
            v8 = v8;
            v3 = v3;
            ++v9;
            v4 = v4;
            v5 = v5;
        }
        return (int)v10;
    }

    public static int mulAddTo(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int mulWord(int v, int[] arr_v, int[] arr_v1, int v1) {
    }

    public static int mulWordAddExt(int v, int[] arr_v, int v1, int[] arr_v1, int v2) {
        long v3 = ((long)v) & 0xFFFFFFFFL;
        long v4 = (((long)arr_v[v1]) & 0xFFFFFFFFL) * v3 + (((long)arr_v1[v2]) & 0xFFFFFFFFL);
        arr_v1[v2] = (int)v4;
        int v5 = v2 + 1;
        long v6 = (v4 >>> 0x20) + ((((long)arr_v[v1 + 1]) & 0xFFFFFFFFL) * v3 + (((long)arr_v1[v5]) & 0xFFFFFFFFL));
        arr_v1[v5] = (int)v6;
        int v7 = v2 + 2;
        long v8 = (v6 >>> 0x20) + ((((long)arr_v[v1 + 2]) & 0xFFFFFFFFL) * v3 + (((long)arr_v1[v7]) & 0xFFFFFFFFL));
        arr_v1[v7] = (int)v8;
        int v9 = v2 + 3;
        long v10 = (v8 >>> 0x20) + ((((long)arr_v[v1 + 3]) & 0xFFFFFFFFL) * v3 + (((long)arr_v1[v9]) & 0xFFFFFFFFL));
        arr_v1[v9] = (int)v10;
        int v11 = v2 + 4;
        long v12 = (v10 >>> 0x20) + ((((long)arr_v[v1 + 4]) & 0xFFFFFFFFL) * v3 + (((long)arr_v1[v11]) & 0xFFFFFFFFL));
        arr_v1[v11] = (int)v12;
        int v13 = v2 + 5;
        long v14 = (v12 >>> 0x20) + (v3 * (((long)arr_v[v1 + 5]) & 0xFFFFFFFFL) + (((long)arr_v1[v13]) & 0xFFFFFFFFL));
        arr_v1[v13] = (int)v14;
        return (int)(v14 >>> 0x20);
    }

    public static int mulWordDwordAdd(int v, long v1, int[] arr_v, int v2) {
    }

    public static void square(int[] arr_v, int v, int[] arr_v1, int v1) {
    }

    public static void square(int[] arr_v, int[] arr_v1) {
    }

    public static int sub(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
        long v3 = (((long)arr_v[v]) & 0xFFFFFFFFL) - (((long)arr_v1[v1]) & 0xFFFFFFFFL);
        arr_v2[v2] = (int)v3;
        long v4 = (v3 >> 0x20) + ((((long)arr_v[v + 1]) & 0xFFFFFFFFL) - (((long)arr_v1[v1 + 1]) & 0xFFFFFFFFL));
        arr_v2[v2 + 1] = (int)v4;
        long v5 = (v4 >> 0x20) + ((((long)arr_v[v + 2]) & 0xFFFFFFFFL) - (((long)arr_v1[v1 + 2]) & 0xFFFFFFFFL));
        arr_v2[v2 + 2] = (int)v5;
        long v6 = (v5 >> 0x20) + ((((long)arr_v[v + 3]) & 0xFFFFFFFFL) - (((long)arr_v1[v1 + 3]) & 0xFFFFFFFFL));
        arr_v2[v2 + 3] = (int)v6;
        long v7 = (v6 >> 0x20) + ((((long)arr_v[v + 4]) & 0xFFFFFFFFL) - (((long)arr_v1[v1 + 4]) & 0xFFFFFFFFL));
        arr_v2[v2 + 4] = (int)v7;
        long v8 = (v7 >> 0x20) + ((((long)arr_v[v + 5]) & 0xFFFFFFFFL) - (((long)arr_v1[v1 + 5]) & 0xFFFFFFFFL));
        arr_v2[v2 + 5] = (int)v8;
        return (int)(v8 >> 0x20);
    }

    public static int sub(int[] arr_v, int[] arr_v1, int[] arr_v2) {
        long v = (((long)arr_v[0]) & 0xFFFFFFFFL) - (((long)arr_v1[0]) & 0xFFFFFFFFL);
        arr_v2[0] = (int)v;
        long v1 = (v >> 0x20) + ((((long)arr_v[1]) & 0xFFFFFFFFL) - (((long)arr_v1[1]) & 0xFFFFFFFFL));
        arr_v2[1] = (int)v1;
        long v2 = (v1 >> 0x20) + ((((long)arr_v[2]) & 0xFFFFFFFFL) - (((long)arr_v1[2]) & 0xFFFFFFFFL));
        arr_v2[2] = (int)v2;
        long v3 = (v2 >> 0x20) + ((((long)arr_v[3]) & 0xFFFFFFFFL) - (((long)arr_v1[3]) & 0xFFFFFFFFL));
        arr_v2[3] = (int)v3;
        long v4 = (v3 >> 0x20) + ((((long)arr_v[4]) & 0xFFFFFFFFL) - (((long)arr_v1[4]) & 0xFFFFFFFFL));
        arr_v2[4] = (int)v4;
        long v5 = (v4 >> 0x20) + ((((long)arr_v[5]) & 0xFFFFFFFFL) - (((long)arr_v1[5]) & 0xFFFFFFFFL));
        arr_v2[5] = (int)v5;
        return (int)(v5 >> 0x20);
    }

    public static int subBothFrom(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int subFrom(int[] arr_v, int v, int[] arr_v1, int v1) {
    }

    public static int subFrom(int[] arr_v, int[] arr_v1) {
    }

    public static BigInteger toBigInteger(int[] arr_v) {
    }

    public static BigInteger toBigInteger64(long[] arr_v) {
    }

    public static void zero(int[] arr_v) {
    }
}

