package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.raw.Nat256;

public class SecP256R1Field {
    private static final long M;
    static final int[] P;
    private static final int P7;
    static final int[] PExt;
    private static final int PExt15;

    static {
        SecP256R1Field.P = new int[]{-1, -1, -1, 0, 0, 0, 1, -1};
        SecP256R1Field.PExt = new int[]{1, 0, 0, -2, -1, -1, -2, 1, -2, 1, -2, 1, 1, -2, 2, -2};
    }

    public static void add(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void addExt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void addOne(int[] arr_v, int[] arr_v1) {
    }

    private static void addPInvTo(int[] arr_v) {
        long v = (((long)arr_v[0]) & 0xFFFFFFFFL) + 1L;
        arr_v[0] = (int)v;
        long v1 = v >> 0x20;
        if(v1 != 0L) {
            long v2 = v1 + (((long)arr_v[1]) & 0xFFFFFFFFL);
            arr_v[1] = (int)v2;
            long v3 = (v2 >> 0x20) + (((long)arr_v[2]) & 0xFFFFFFFFL);
            arr_v[2] = (int)v3;
            v1 = v3 >> 0x20;
        }
        long v4 = v1 + ((((long)arr_v[3]) & 0xFFFFFFFFL) - 1L);
        arr_v[3] = (int)v4;
        long v5 = v4 >> 0x20;
        if(v5 != 0L) {
            long v6 = v5 + (((long)arr_v[4]) & 0xFFFFFFFFL);
            arr_v[4] = (int)v6;
            long v7 = (v6 >> 0x20) + (((long)arr_v[5]) & 0xFFFFFFFFL);
            arr_v[5] = (int)v7;
            v5 = v7 >> 0x20;
        }
        long v8 = v5 + ((((long)arr_v[6]) & 0xFFFFFFFFL) - 1L);
        arr_v[6] = (int)v8;
        arr_v[7] = (int)((v8 >> 0x20) + ((0xFFFFFFFFL & ((long)arr_v[7])) + 1L));
    }

    public static int[] fromBigInteger(BigInteger bigInteger0) {
    }

    public static void half(int[] arr_v, int[] arr_v1) {
    }

    public static void multiply(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void multiplyAddToExt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void negate(int[] arr_v, int[] arr_v1) {
        if(Nat256.isZero(arr_v)) {
            Nat256.zero(arr_v1);
            return;
        }
        Nat256.sub(SecP256R1Field.P, arr_v, arr_v1);
    }

    public static void reduce(int[] arr_v, int[] arr_v1) {
    }

    public static void reduce32(int v, int[] arr_v) {
    }

    public static void square(int[] arr_v, int[] arr_v1) {
    }

    public static void squareN(int[] arr_v, int v, int[] arr_v1) {
    }

    private static void subPInvFrom(int[] arr_v) {
        long v = (((long)arr_v[0]) & 0xFFFFFFFFL) - 1L;
        arr_v[0] = (int)v;
        long v1 = v >> 0x20;
        if(v1 != 0L) {
            long v2 = v1 + (((long)arr_v[1]) & 0xFFFFFFFFL);
            arr_v[1] = (int)v2;
            long v3 = (v2 >> 0x20) + (((long)arr_v[2]) & 0xFFFFFFFFL);
            arr_v[2] = (int)v3;
            v1 = v3 >> 0x20;
        }
        long v4 = v1 + ((((long)arr_v[3]) & 0xFFFFFFFFL) + 1L);
        arr_v[3] = (int)v4;
        long v5 = v4 >> 0x20;
        if(v5 != 0L) {
            long v6 = v5 + (((long)arr_v[4]) & 0xFFFFFFFFL);
            arr_v[4] = (int)v6;
            long v7 = (v6 >> 0x20) + (((long)arr_v[5]) & 0xFFFFFFFFL);
            arr_v[5] = (int)v7;
            v5 = v7 >> 0x20;
        }
        long v8 = v5 + ((((long)arr_v[6]) & 0xFFFFFFFFL) + 1L);
        arr_v[6] = (int)v8;
        arr_v[7] = (int)((v8 >> 0x20) + ((0xFFFFFFFFL & ((long)arr_v[7])) - 1L));
    }

    public static void subtract(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void subtractExt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void twice(int[] arr_v, int[] arr_v1) {
    }
}

