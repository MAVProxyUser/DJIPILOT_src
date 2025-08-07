package org.bouncycastle.math.raw;

import java.math.BigInteger;
import org.bouncycastle.util.Pack;

public abstract class Nat224 {
    private static final long M;

    public static int add(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
    }

    public static int add(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int addBothTo(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
    }

    public static int addBothTo(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int addTo(int[] arr_v, int v, int[] arr_v1, int v1, int v2) {
    }

    public static int addTo(int[] arr_v, int[] arr_v1) {
        long v = (((long)arr_v[0]) & 0xFFFFFFFFL) + (((long)arr_v1[0]) & 0xFFFFFFFFL);
        arr_v1[0] = (int)v;
        long v1 = (v >>> 0x20) + ((((long)arr_v[1]) & 0xFFFFFFFFL) + (((long)arr_v1[1]) & 0xFFFFFFFFL));
        arr_v1[1] = (int)v1;
        long v2 = (v1 >>> 0x20) + ((((long)arr_v[2]) & 0xFFFFFFFFL) + (((long)arr_v1[2]) & 0xFFFFFFFFL));
        arr_v1[2] = (int)v2;
        long v3 = (v2 >>> 0x20) + ((((long)arr_v[3]) & 0xFFFFFFFFL) + (((long)arr_v1[3]) & 0xFFFFFFFFL));
        arr_v1[3] = (int)v3;
        long v4 = (v3 >>> 0x20) + ((((long)arr_v[4]) & 0xFFFFFFFFL) + (((long)arr_v1[4]) & 0xFFFFFFFFL));
        arr_v1[4] = (int)v4;
        long v5 = (v4 >>> 0x20) + ((((long)arr_v[5]) & 0xFFFFFFFFL) + (((long)arr_v1[5]) & 0xFFFFFFFFL));
        arr_v1[5] = (int)v5;
        long v6 = (v5 >>> 0x20) + ((((long)arr_v[6]) & 0xFFFFFFFFL) + (0xFFFFFFFFL & ((long)arr_v1[6])));
        arr_v1[6] = (int)v6;
        return (int)(v6 >>> 0x20);
    }

    public static int addToEachOther(int[] arr_v, int v, int[] arr_v1, int v1) {
    }

    public static void copy(int[] arr_v, int[] arr_v1) {
        arr_v1[0] = arr_v[0];
        arr_v1[1] = arr_v[1];
        arr_v1[2] = arr_v[2];
        arr_v1[3] = arr_v[3];
        arr_v1[4] = arr_v[4];
        arr_v1[5] = arr_v[5];
        arr_v1[6] = arr_v[6];
    }

    public static int[] create() {
    }

    public static int[] createExt() {
    }

    public static boolean diff(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
        boolean z = Nat224.gte(arr_v, v, arr_v1, v1);
        if(z) {
            Nat224.sub(arr_v, v, arr_v1, v1, arr_v2, v2);
            return z;
        }
        Nat224.sub(arr_v1, v1, arr_v, v, arr_v2, v2);
        return z;
    }

    public static boolean eq(int[] arr_v, int[] arr_v1) {
    }

    public static int[] fromBigInteger(BigInteger bigInteger0) {
        if(bigInteger0.signum() >= 0 && bigInteger0.bitLength() <= 0xE0) {
            int[] arr_v = Nat224.create();
            for(int v = 0; bigInteger0.signum() != 0; ++v) {
                arr_v[v] = bigInteger0.intValue();
                bigInteger0 = bigInteger0.shiftRight(0x20);
            }
            return arr_v;
        }
        throw new IllegalArgumentException();
    }

    public static int getBit(int[] arr_v, int v) {
    }

    public static boolean gte(int[] arr_v, int v, int[] arr_v1, int v1) {
        for(int v2 = 6; v2 >= 0; --v2) {
            int v3 = arr_v[v + v2] ^ 0x80000000;
            int v4 = 0x80000000 ^ arr_v1[v1 + v2];
            if(v3 < v4) {
                return false;
            }
            if(v3 > v4) {
                return true;
            }
        }
        return true;
    }

    public static boolean gte(int[] arr_v, int[] arr_v1) {
    }

    public static boolean isOne(int[] arr_v) {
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
        long v3 = (((long)v) & 0xFFFFFFFFL) * (((long)v1) & 0xFFFFFFFFL) + (((long)arr_v[v2]) & 0xFFFFFFFFL);
        arr_v[v2] = (int)v3;
        long v4 = (v3 >>> 0x20) + ((((long)v1) & 0xFFFFFFFFL) + (((long)arr_v[v2 + 1]) & 0xFFFFFFFFL));
        arr_v[v2 + 1] = (int)v4;
        long v5 = (v4 >>> 0x20) + (((long)arr_v[v2 + 2]) & 0xFFFFFFFFL);
        arr_v[v2 + 2] = (int)v5;
        return v5 >>> 0x20 == 0L ? 0 : Nat.incAt(7, arr_v, v2, 3);
    }

    public static int mulAddTo(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
    }

    public static int mulAddTo(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int mulByWord(int v, int[] arr_v) {
    }

    public static int mulByWordAddTo(int v, int[] arr_v, int[] arr_v1) {
        long v1 = ((long)v) & 0xFFFFFFFFL;
        long v2 = (((long)arr_v1[0]) & 0xFFFFFFFFL) * v1 + (((long)arr_v[0]) & 0xFFFFFFFFL);
        arr_v1[0] = (int)v2;
        long v3 = (v2 >>> 0x20) + ((((long)arr_v1[1]) & 0xFFFFFFFFL) * v1 + (((long)arr_v[1]) & 0xFFFFFFFFL));
        arr_v1[1] = (int)v3;
        long v4 = (v3 >>> 0x20) + ((((long)arr_v1[2]) & 0xFFFFFFFFL) * v1 + (((long)arr_v[2]) & 0xFFFFFFFFL));
        arr_v1[2] = (int)v4;
        long v5 = (v4 >>> 0x20) + ((((long)arr_v1[3]) & 0xFFFFFFFFL) * v1 + (((long)arr_v[3]) & 0xFFFFFFFFL));
        arr_v1[3] = (int)v5;
        long v6 = (v5 >>> 0x20) + ((((long)arr_v1[4]) & 0xFFFFFFFFL) * v1 + (((long)arr_v[4]) & 0xFFFFFFFFL));
        arr_v1[4] = (int)v6;
        long v7 = (v6 >>> 0x20) + ((((long)arr_v1[5]) & 0xFFFFFFFFL) * v1 + (((long)arr_v[5]) & 0xFFFFFFFFL));
        arr_v1[5] = (int)v7;
        long v8 = (v7 >>> 0x20) + (v1 * (((long)arr_v1[6]) & 0xFFFFFFFFL) + (0xFFFFFFFFL & ((long)arr_v[6])));
        arr_v1[6] = (int)v8;
        return (int)(v8 >>> 0x20);
    }

    public static int mulWord(int v, int[] arr_v, int[] arr_v1, int v1) {
        long v2 = 0L;
        int v3 = 0;
        do {
            long v4 = v2 + (((long)arr_v[v3]) & 0xFFFFFFFFL) * (((long)v) & 0xFFFFFFFFL);
            arr_v1[v1 + v3] = (int)v4;
            v2 = v4 >>> 0x20;
            ++v3;
        }
        while(v3 < 7);
        return (int)v2;
    }

    public static int mulWordAddTo(int v, int[] arr_v, int v1, int[] arr_v1, int v2) {
    }

    public static int mulWordDwordAdd(int v, long v1, int[] arr_v, int v2) {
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
    }

    public static int subFrom(int[] arr_v, int[] arr_v1) {
    }

    public static BigInteger toBigInteger(int[] arr_v) {
        byte[] arr_b = new byte[28];
        for(int v = 0; v < 7; ++v) {
            int v1 = arr_v[v];
            if(v1 != 0) {
                Pack.intToBigEndian(v1, arr_b, 6 - v << 2);
            }
        }
        return new BigInteger(1, arr_b);
    }

    public static void zero(int[] arr_v) {
        arr_v[0] = 0;
        arr_v[1] = 0;
        arr_v[2] = 0;
        arr_v[3] = 0;
        arr_v[4] = 0;
        arr_v[5] = 0;
        arr_v[6] = 0;
    }
}

