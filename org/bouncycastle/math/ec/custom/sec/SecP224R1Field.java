package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.raw.Nat224;
import org.bouncycastle.math.raw.Nat;

public class SecP224R1Field {
    private static final long M;
    static final int[] P;
    private static final int P6;
    static final int[] PExt;
    private static final int PExt13;
    private static final int[] PExtInv;

    static {
    }

    public static void add(int[] arr_v, int[] arr_v1, int[] arr_v2) {
        if(Nat224.add(arr_v, arr_v1, arr_v2) != 0 || arr_v2[6] == -1 && (Nat224.gte(arr_v2, SecP224R1Field.P))) {
            SecP224R1Field.addPInvTo(arr_v2);
        }
    }

    public static void addExt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void addOne(int[] arr_v, int[] arr_v1) {
        if(Nat.inc(7, arr_v, arr_v1) != 0 || arr_v1[6] == -1 && (Nat224.gte(arr_v1, SecP224R1Field.P))) {
            SecP224R1Field.addPInvTo(arr_v1);
        }
    }

    private static void addPInvTo(int[] arr_v) {
    }

    public static int[] fromBigInteger(BigInteger bigInteger0) {
        int[] arr_v = Nat224.fromBigInteger(bigInteger0);
        if(arr_v[6] == -1 && (Nat224.gte(arr_v, SecP224R1Field.P))) {
            Nat224.subFrom(SecP224R1Field.P, arr_v);
        }
        return arr_v;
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
        long v6;
        if(v == 0) {
            v6 = 0L;
        }
        else {
            long v1 = (((long)arr_v[0]) & 0xFFFFFFFFL) - (((long)v) & 0xFFFFFFFFL);
            arr_v[0] = (int)v1;
            long v2 = v1 >> 0x20;
            if(v2 != 0L) {
                long v3 = v2 + (((long)arr_v[1]) & 0xFFFFFFFFL);
                arr_v[1] = (int)v3;
                long v4 = (v3 >> 0x20) + (((long)arr_v[2]) & 0xFFFFFFFFL);
                arr_v[2] = (int)v4;
                v2 = v4 >> 0x20;
            }
            long v5 = v2 + ((0xFFFFFFFFL & ((long)arr_v[3])) + (((long)v) & 0xFFFFFFFFL));
            arr_v[3] = (int)v5;
            v6 = v5 >> 0x20;
        }
        if(v6 != 0L && Nat.incAt(7, arr_v, 4) != 0 || arr_v[6] == -1 && (Nat224.gte(arr_v, SecP224R1Field.P))) {
            SecP224R1Field.addPInvTo(arr_v);
        }
    }

    public static void square(int[] arr_v, int[] arr_v1) {
    }

    public static void squareN(int[] arr_v, int v, int[] arr_v1) {
    }

    private static void subPInvFrom(int[] arr_v) {
    }

    public static void subtract(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void subtractExt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void twice(int[] arr_v, int[] arr_v1) {
        if(Nat.shiftUpBit(7, arr_v, 0, arr_v1) != 0 || arr_v1[6] == -1 && (Nat224.gte(arr_v1, SecP224R1Field.P))) {
            SecP224R1Field.addPInvTo(arr_v1);
        }
    }
}

