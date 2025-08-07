package org.bouncycastle.math.raw;

import java.math.BigInteger;

public abstract class Nat160 {
    private static final long M;

    public static int add(int[] arr_v, int[] arr_v1, int[] arr_v2) {
        long v = (((long)arr_v[0]) & 0xFFFFFFFFL) + (((long)arr_v1[0]) & 0xFFFFFFFFL);
        arr_v2[0] = (int)v;
        long v1 = (v >>> 0x20) + ((((long)arr_v[1]) & 0xFFFFFFFFL) + (((long)arr_v1[1]) & 0xFFFFFFFFL));
        arr_v2[1] = (int)v1;
        long v2 = (v1 >>> 0x20) + ((((long)arr_v[2]) & 0xFFFFFFFFL) + (((long)arr_v1[2]) & 0xFFFFFFFFL));
        arr_v2[2] = (int)v2;
        long v3 = (v2 >>> 0x20) + ((((long)arr_v[3]) & 0xFFFFFFFFL) + (((long)arr_v1[3]) & 0xFFFFFFFFL));
        arr_v2[3] = (int)v3;
        long v4 = (v3 >>> 0x20) + ((((long)arr_v[4]) & 0xFFFFFFFFL) + (((long)arr_v1[4]) & 0xFFFFFFFFL));
        arr_v2[4] = (int)v4;
        return (int)(v4 >>> 0x20);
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
        arr_v1[0] = arr_v[0];
        arr_v1[1] = arr_v[1];
        arr_v1[2] = arr_v[2];
        arr_v1[3] = arr_v[3];
        arr_v1[4] = arr_v[4];
    }

    public static int[] create() {
    }

    public static int[] createExt() {
    }

    public static boolean diff(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
    }

    public static boolean eq(int[] arr_v, int[] arr_v1) {
    }

    public static int[] fromBigInteger(BigInteger bigInteger0) {
    }

    public static int getBit(int[] arr_v, int v) {
    }

    public static boolean gte(int[] arr_v, int v, int[] arr_v1, int v1) {
    }

    public static boolean gte(int[] arr_v, int[] arr_v1) {
    }

    public static boolean isOne(int[] arr_v) {
        if(arr_v[0] != 1) {
            return false;
        }
        for(int v = 1; v < 5; ++v) {
            if(arr_v[v] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero(int[] arr_v) {
    }

    public static void mul(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
    }

    public static void mul(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static long mul33Add(int v, int[] arr_v, int v1, int[] arr_v1, int v2, int[] arr_v2, int v3) {
    }

    public static int mul33DWordAdd(int v, long v1, int[] arr_v, int v2) {
    }

    public static int mul33WordAdd(int v, int v1, int[] arr_v, int v2) {
    }

    public static int mulAddTo(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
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
        long v12 = (v10 >>> 0x20) + (v3 * (((long)arr_v[v1 + 4]) & 0xFFFFFFFFL) + (((long)arr_v1[v11]) & 0xFFFFFFFFL));
        arr_v1[v11] = (int)v12;
        return (int)(v12 >>> 0x20);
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
        return (int)(v4 >> 0x20);
    }

    public static int subBothFrom(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int subFrom(int[] arr_v, int v, int[] arr_v1, int v1) {
    }

    public static int subFrom(int[] arr_v, int[] arr_v1) {
    }

    public static BigInteger toBigInteger(int[] arr_v) {
    }

    public static void zero(int[] arr_v) {
    }
}

