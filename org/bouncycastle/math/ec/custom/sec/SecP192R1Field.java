package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.raw.Nat;

public class SecP192R1Field {
    private static final long M;
    static final int[] P;
    private static final int P5;
    static final int[] PExt;
    private static final int PExt11;
    private static final int[] PExtInv;

    static {
    }

    public static void add(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void addExt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void addOne(int[] arr_v, int[] arr_v1) {
    }

    private static void addPInvTo(int[] arr_v) {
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
            v1 = v2 >> 0x20;
        }
        long v3 = v1 + ((0xFFFFFFFFL & ((long)arr_v[2])) - 1L);
        arr_v[2] = (int)v3;
        if(v3 >> 0x20 != 0L) {
            Nat.decAt(6, arr_v, 3);
        }
    }

    public static void subtract(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void subtractExt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void twice(int[] arr_v, int[] arr_v1) {
    }
}

