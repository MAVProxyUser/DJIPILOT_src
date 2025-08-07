package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.raw.Nat128;
import org.bouncycastle.math.raw.Nat;

public class SecP128R1Field {
    private static final long M;
    static final int[] P;
    private static final int P3;
    static final int[] PExt;
    private static final int PExt7;
    private static final int[] PExtInv;

    static {
        SecP128R1Field.P = new int[]{-1, -1, -1, -3};
        SecP128R1Field.PExt = new int[]{1, 0, 0, 4, -2, -1, 3, -4};
        SecP128R1Field.PExtInv = new int[]{-1, -1, -1, -5, 1, 0, -4, 3};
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
        arr_v[3] = (int)(v1 + ((0xFFFFFFFFL & ((long)arr_v[3])) + 2L));
    }

    public static int[] fromBigInteger(BigInteger bigInteger0) {
    }

    public static void half(int[] arr_v, int[] arr_v1) {
    }

    public static void multiply(int[] arr_v, int[] arr_v1, int[] arr_v2) {
        int[] arr_v3 = Nat128.createExt();
        Nat128.mul(arr_v, arr_v1, arr_v3);
        SecP128R1Field.reduce(arr_v3, arr_v2);
    }

    public static void multiplyAddToExt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void negate(int[] arr_v, int[] arr_v1) {
        if(Nat128.isZero(arr_v)) {
            Nat128.zero(arr_v1);
            return;
        }
        Nat128.sub(SecP128R1Field.P, arr_v, arr_v1);
    }

    public static void reduce(int[] arr_v, int[] arr_v1) {
    }

    public static void reduce32(int v, int[] arr_v) {
    }

    public static void square(int[] arr_v, int[] arr_v1) {
    }

    public static void squareN(int[] arr_v, int v, int[] arr_v1) {
        int[] arr_v2 = Nat128.createExt();
        Nat128.square(arr_v, arr_v2);
        while(true) {
            SecP128R1Field.reduce(arr_v2, arr_v1);
            --v;
            if(v <= 0) {
                return;
            }
            Nat128.square(arr_v1, arr_v2);
        }
    }

    private static void subPInvFrom(int[] arr_v) {
    }

    public static void subtract(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void subtractExt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
        if(Nat.sub(10, arr_v, arr_v1, arr_v2) != 0) {
            Nat.subFrom(SecP128R1Field.PExtInv.length, SecP128R1Field.PExtInv, arr_v2);
        }
    }

    public static void twice(int[] arr_v, int[] arr_v1) {
    }
}

