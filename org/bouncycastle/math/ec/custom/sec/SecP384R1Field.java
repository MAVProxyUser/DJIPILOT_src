package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.raw.Nat;

public class SecP384R1Field {
    private static final long M;
    static final int[] P;
    private static final int P11;
    static final int[] PExt;
    private static final int PExt23;
    private static final int[] PExtInv;

    static {
        SecP384R1Field.P = new int[]{-1, 0, 0, -1, -2, -1, -1, -1, -1, -1, -1, -1};
        SecP384R1Field.PExt = new int[]{1, -2, 0, 2, 0, -2, 0, 2, 1, 0, 0, 0, -2, 1, 0, -2, -3, -1, -1, -1, -1, -1, -1, -1};
        SecP384R1Field.PExtInv = new int[]{-1, 1, -1, -3, -1, 1, -1, -3, -2, -1, -1, -1, 1, -2, -1, 1, 2};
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
        int[] arr_v = Nat.fromBigInteger(0x180, bigInteger0);
        if(arr_v[11] == -1 && (Nat.gte(12, arr_v, SecP384R1Field.P))) {
            Nat.subFrom(12, SecP384R1Field.P, arr_v);
        }
        return arr_v;
    }

    public static void half(int[] arr_v, int[] arr_v1) {
    }

    public static void multiply(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void negate(int[] arr_v, int[] arr_v1) {
    }

    public static void reduce(int[] arr_v, int[] arr_v1) {
        long v = ((long)arr_v[16]) & 0xFFFFFFFFL;
        long v1 = ((long)arr_v[17]) & 0xFFFFFFFFL;
        long v2 = ((long)arr_v[18]) & 0xFFFFFFFFL;
        long v3 = ((long)arr_v[19]) & 0xFFFFFFFFL;
        long v4 = ((long)arr_v[20]) & 0xFFFFFFFFL;
        long v5 = ((long)arr_v[21]) & 0xFFFFFFFFL;
        long v6 = ((long)arr_v[22]) & 0xFFFFFFFFL;
        long v7 = ((long)arr_v[23]) & 0xFFFFFFFFL;
        long v8 = (((long)arr_v[12]) & 0xFFFFFFFFL) + v4 - 1L;
        long v9 = (((long)arr_v[13]) & 0xFFFFFFFFL) + v6;
        long v10 = (((long)arr_v[14]) & 0xFFFFFFFFL) + v6 + v7;
        long v11 = (((long)arr_v[15]) & 0xFFFFFFFFL) + v7;
        long v12 = v1 + v5;
        long v13 = v5 - v7;
        long v14 = v8 + v13;
        long v15 = v6 - v7;
        long v16 = (((long)arr_v[0]) & 0xFFFFFFFFL) + v14;
        arr_v1[0] = (int)v16;
        long v17 = (v16 >> 0x20) + ((((long)arr_v[1]) & 0xFFFFFFFFL) + v7 - v8 + v9);
        arr_v1[1] = (int)v17;
        long v18 = (v17 >> 0x20) + ((((long)arr_v[2]) & 0xFFFFFFFFL) - v5 - v9 + v10);
        arr_v1[2] = (int)v18;
        long v19 = (v18 >> 0x20) + ((((long)arr_v[3]) & 0xFFFFFFFFL) - v10 + v11 + v14);
        arr_v1[3] = (int)v19;
        long v20 = (v19 >> 0x20) + ((((long)arr_v[4]) & 0xFFFFFFFFL) + v + v5 + v9 - v11 + v14);
        arr_v1[4] = (int)v20;
        long v21 = (v20 >> 0x20) + ((((long)arr_v[5]) & 0xFFFFFFFFL) - v + v9 + v10 + v12);
        arr_v1[5] = (int)v21;
        long v22 = (v21 >> 0x20) + ((((long)arr_v[6]) & 0xFFFFFFFFL) + v2 - v1 + v10 + v11);
        arr_v1[6] = (int)v22;
        long v23 = (v22 >> 0x20) + ((((long)arr_v[7]) & 0xFFFFFFFFL) + v + v3 - v2 + v11);
        arr_v1[7] = (int)v23;
        long v24 = (v23 >> 0x20) + ((((long)arr_v[8]) & 0xFFFFFFFFL) + v + v1 + v4 - v3);
        arr_v1[8] = (int)v24;
        long v25 = (v24 >> 0x20) + ((((long)arr_v[9]) & 0xFFFFFFFFL) + v2 - v4 + v12);
        arr_v1[9] = (int)v25;
        long v26 = (v25 >> 0x20) + ((((long)arr_v[10]) & 0xFFFFFFFFL) + v2 + v3 - v13 + v15);
        arr_v1[10] = (int)v26;
        long v27 = (v26 >> 0x20) + ((((long)arr_v[11]) & 0xFFFFFFFFL) + v3 + v4 - v15);
        arr_v1[11] = (int)v27;
        SecP384R1Field.reduce32(((int)((v27 >> 0x20) + 1L)), arr_v1);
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
        long v1 = (v >> 0x20) + ((((long)arr_v[1]) & 0xFFFFFFFFL) + 1L);
        arr_v[1] = (int)v1;
        long v2 = v1 >> 0x20;
        if(v2 != 0L) {
            long v3 = v2 + (((long)arr_v[2]) & 0xFFFFFFFFL);
            arr_v[2] = (int)v3;
            v2 = v3 >> 0x20;
        }
        long v4 = v2 + ((((long)arr_v[3]) & 0xFFFFFFFFL) - 1L);
        arr_v[3] = (int)v4;
        long v5 = (v4 >> 0x20) + ((0xFFFFFFFFL & ((long)arr_v[4])) - 1L);
        arr_v[4] = (int)v5;
        if(v5 >> 0x20 != 0L) {
            Nat.decAt(12, arr_v, 5);
        }
    }

    public static void subtract(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void subtractExt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
        if(Nat.sub(24, arr_v, arr_v1, arr_v2) != 0 && Nat.subFrom(SecP384R1Field.PExtInv.length, SecP384R1Field.PExtInv, arr_v2) != 0) {
            Nat.decAt(24, arr_v2, SecP384R1Field.PExtInv.length);
        }
    }

    public static void twice(int[] arr_v, int[] arr_v1) {
        if(Nat.shiftUpBit(12, arr_v, 0, arr_v1) != 0 || arr_v1[11] == -1 && (Nat.gte(12, arr_v1, SecP384R1Field.P))) {
            SecP384R1Field.addPInvTo(arr_v1);
        }
    }
}

