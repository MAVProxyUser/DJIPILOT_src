package org.bouncycastle.math.raw;

import java.math.BigInteger;
import org.bouncycastle.util.Pack;

public abstract class Nat128 {
    private static final long M;

    public static int add(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int addBothTo(int[] arr_v, int[] arr_v1, int[] arr_v2) {
        long v = (((long)arr_v[0]) & 0xFFFFFFFFL) + (((long)arr_v1[0]) & 0xFFFFFFFFL) + (((long)arr_v2[0]) & 0xFFFFFFFFL);
        arr_v2[0] = (int)v;
        long v1 = (v >>> 0x20) + ((((long)arr_v[1]) & 0xFFFFFFFFL) + (((long)arr_v1[1]) & 0xFFFFFFFFL) + (((long)arr_v2[1]) & 0xFFFFFFFFL));
        arr_v2[1] = (int)v1;
        long v2 = (v1 >>> 0x20) + ((((long)arr_v[2]) & 0xFFFFFFFFL) + (((long)arr_v1[2]) & 0xFFFFFFFFL) + (((long)arr_v2[2]) & 0xFFFFFFFFL));
        arr_v2[2] = (int)v2;
        long v3 = (v2 >>> 0x20) + ((((long)arr_v[3]) & 0xFFFFFFFFL) + (((long)arr_v1[3]) & 0xFFFFFFFFL) + (((long)arr_v2[3]) & 0xFFFFFFFFL));
        arr_v2[3] = (int)v3;
        return (int)(v3 >>> 0x20);
    }

    public static int addTo(int[] arr_v, int v, int[] arr_v1, int v1, int v2) {
        long v3 = (((long)v2) & 0xFFFFFFFFL) + ((((long)arr_v[v]) & 0xFFFFFFFFL) + (((long)arr_v1[v1]) & 0xFFFFFFFFL));
        arr_v1[v1] = (int)v3;
        int v4 = v1 + 1;
        long v5 = (v3 >>> 0x20) + ((((long)arr_v[v + 1]) & 0xFFFFFFFFL) + (((long)arr_v1[v4]) & 0xFFFFFFFFL));
        arr_v1[v4] = (int)v5;
        int v6 = v1 + 2;
        long v7 = (v5 >>> 0x20) + ((((long)arr_v[v + 2]) & 0xFFFFFFFFL) + (((long)arr_v1[v6]) & 0xFFFFFFFFL));
        arr_v1[v6] = (int)v7;
        int v8 = v1 + 3;
        long v9 = (v7 >>> 0x20) + ((((long)arr_v[v + 3]) & 0xFFFFFFFFL) + (0xFFFFFFFFL & ((long)arr_v1[v8])));
        arr_v1[v8] = (int)v9;
        return (int)(v9 >>> 0x20);
    }

    public static int addTo(int[] arr_v, int[] arr_v1) {
        long v = (((long)arr_v[0]) & 0xFFFFFFFFL) + (((long)arr_v1[0]) & 0xFFFFFFFFL);
        arr_v1[0] = (int)v;
        long v1 = (v >>> 0x20) + ((((long)arr_v[1]) & 0xFFFFFFFFL) + (((long)arr_v1[1]) & 0xFFFFFFFFL));
        arr_v1[1] = (int)v1;
        long v2 = (v1 >>> 0x20) + ((((long)arr_v[2]) & 0xFFFFFFFFL) + (((long)arr_v1[2]) & 0xFFFFFFFFL));
        arr_v1[2] = (int)v2;
        long v3 = (v2 >>> 0x20) + ((((long)arr_v[3]) & 0xFFFFFFFFL) + (0xFFFFFFFFL & ((long)arr_v1[3])));
        arr_v1[3] = (int)v3;
        return (int)(v3 >>> 0x20);
    }

    public static int addToEachOther(int[] arr_v, int v, int[] arr_v1, int v1) {
    }

    public static void copy(int[] arr_v, int[] arr_v1) {
    }

    public static void copy64(long[] arr_v, long[] arr_v1) {
    }

    public static int[] create() {
        return new int[4];
    }

    public static long[] create64() {
    }

    public static int[] createExt() {
    }

    public static long[] createExt64() {
    }

    public static boolean diff(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
    }

    public static boolean eq(int[] arr_v, int[] arr_v1) {
        for(int v = 3; v >= 0; --v) {
            if(arr_v[v] != arr_v1[v]) {
                return false;
            }
        }
        return true;
    }

    public static boolean eq64(long[] arr_v, long[] arr_v1) {
    }

    public static int[] fromBigInteger(BigInteger bigInteger0) {
    }

    public static long[] fromBigInteger64(BigInteger bigInteger0) {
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
        long v = ((long)arr_v1[0]) & 0xFFFFFFFFL;
        long v1 = ((long)arr_v1[1]) & 0xFFFFFFFFL;
        long v2 = ((long)arr_v1[2]) & 0xFFFFFFFFL;
        long v3 = ((long)arr_v1[3]) & 0xFFFFFFFFL;
        long v4 = ((long)arr_v[0]) & 0xFFFFFFFFL;
        long v5 = v4 * v;
        arr_v2[0] = (int)v5;
        long v6 = (v5 >>> 0x20) + v4 * v1;
        arr_v2[1] = (int)v6;
        long v7 = (v6 >>> 0x20) + v4 * v2;
        arr_v2[2] = (int)v7;
        long v8 = (v7 >>> 0x20) + v4 * v3;
        arr_v2[3] = (int)v8;
        arr_v2[4] = (int)(v8 >>> 0x20);
        int v9 = 1;
        while(v9 < 4) {
            long v10 = ((long)arr_v[v9]) & 0xFFFFFFFFL;
            long v11 = v10 * v + (((long)arr_v2[v9]) & 0xFFFFFFFFL);
            arr_v2[v9] = (int)v11;
            long v12 = (v11 >>> 0x20) + (v10 * v1 + (((long)arr_v2[v9 + 1]) & 0xFFFFFFFFL));
            arr_v2[v9 + 1] = (int)v12;
            long v13 = (v12 >>> 0x20) + (v10 * v2 + (((long)arr_v2[v9 + 2]) & 0xFFFFFFFFL));
            arr_v2[v9 + 2] = (int)v13;
            long v14 = (v13 >>> 0x20) + (v10 * v3 + (((long)arr_v2[v9 + 3]) & 0xFFFFFFFFL));
            arr_v2[v9 + 3] = (int)v14;
            arr_v2[v9 + 4] = (int)(v14 >>> 0x20);
            ++v9;
            v = v;
        }
    }

    public static long mul33Add(int v, int[] arr_v, int v1, int[] arr_v1, int v2, int[] arr_v2, int v3) {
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
        int v7 = v2;
        long v8 = 0L;
        int v9 = 0;
        while(v9 < 4) {
            long v10 = ((long)arr_v[v + v9]) & 0xFFFFFFFFL;
            long v11 = v10 * v3 + (((long)arr_v2[v7]) & 0xFFFFFFFFL);
            arr_v2[v7] = (int)v11;
            long v12 = (v11 >>> 0x20) + (v10 * v4 + (((long)arr_v2[v7 + 1]) & 0xFFFFFFFFL));
            arr_v2[v7 + 1] = (int)v12;
            long v13 = (v12 >>> 0x20) + (v10 * v5 + (((long)arr_v2[v7 + 2]) & 0xFFFFFFFFL));
            arr_v2[v7 + 2] = (int)v13;
            long v14 = (v13 >>> 0x20) + (v10 * v6 + (((long)arr_v2[v7 + 3]) & 0xFFFFFFFFL));
            arr_v2[v7 + 3] = (int)v14;
            long v15 = (v14 >>> 0x20) + (v8 + (((long)arr_v2[v7 + 4]) & 0xFFFFFFFFL));
            arr_v2[v7 + 4] = (int)v15;
            v8 = v15 >>> 0x20;
            ++v9;
            ++v7;
            v3 = v3;
            v4 = v4;
            v5 = v5;
        }
        return (int)v8;
    }

    public static int mulAddTo(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int mulWord(int v, int[] arr_v, int[] arr_v1, int v1) {
    }

    public static int mulWordAddExt(int v, int[] arr_v, int v1, int[] arr_v1, int v2) {
    }

    public static int mulWordDwordAdd(int v, long v1, int[] arr_v, int v2) {
    }

    public static int mulWordsAdd(int v, int v1, int[] arr_v, int v2) {
    }

    public static void square(int[] arr_v, int v, int[] arr_v1, int v1) {
    }

    public static void square(int[] arr_v, int[] arr_v1) {
    }

    public static int sub(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
    }

    public static int sub(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int subBothFrom(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int subFrom(int[] arr_v, int v, int[] arr_v1, int v1) {
        long v2 = (((long)arr_v1[v1]) & 0xFFFFFFFFL) - (((long)arr_v[v]) & 0xFFFFFFFFL);
        arr_v1[v1] = (int)v2;
        int v3 = v1 + 1;
        long v4 = (v2 >> 0x20) + ((((long)arr_v1[v3]) & 0xFFFFFFFFL) - (((long)arr_v[v + 1]) & 0xFFFFFFFFL));
        arr_v1[v3] = (int)v4;
        int v5 = v1 + 2;
        long v6 = (v4 >> 0x20) + ((((long)arr_v1[v5]) & 0xFFFFFFFFL) - (((long)arr_v[v + 2]) & 0xFFFFFFFFL));
        arr_v1[v5] = (int)v6;
        int v7 = v1 + 3;
        long v8 = (v6 >> 0x20) + ((((long)arr_v1[v7]) & 0xFFFFFFFFL) - (((long)arr_v[v + 3]) & 0xFFFFFFFFL));
        arr_v1[v7] = (int)v8;
        return (int)(v8 >> 0x20);
    }

    public static int subFrom(int[] arr_v, int[] arr_v1) {
    }

    public static BigInteger toBigInteger(int[] arr_v) {
        byte[] arr_b = new byte[16];
        for(int v = 0; v < 4; ++v) {
            int v1 = arr_v[v];
            if(v1 != 0) {
                Pack.intToBigEndian(v1, arr_b, 3 - v << 2);
            }
        }
        return new BigInteger(1, arr_b);
    }

    public static BigInteger toBigInteger64(long[] arr_v) {
    }

    public static void zero(int[] arr_v) {
        arr_v[0] = 0;
        arr_v[1] = 0;
        arr_v[2] = 0;
        arr_v[3] = 0;
    }
}

