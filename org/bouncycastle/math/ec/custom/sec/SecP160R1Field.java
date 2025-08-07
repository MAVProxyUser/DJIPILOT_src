package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.raw.Nat160;
import org.bouncycastle.math.raw.Nat;

public class SecP160R1Field {
    private static final long M;
    static final int[] P;
    private static final int P4;
    static final int[] PExt;
    private static final int PExt9;
    private static final int[] PExtInv;
    private static final int PInv;

    static {
    }

    public static void add(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void addExt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void addOne(int[] arr_v, int[] arr_v1) {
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
        if(v != 0 && Nat160.mulWordsAdd(0x80000001, v, arr_v, 0) != 0 || arr_v[4] == -1 && (Nat160.gte(arr_v, SecP160R1Field.P))) {
            Nat.addWordTo(5, 0x80000001, arr_v);
        }
    }

    public static void square(int[] arr_v, int[] arr_v1) {
    }

    public static void squareN(int[] arr_v, int v, int[] arr_v1) {
    }

    public static void subtract(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void subtractExt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void twice(int[] arr_v, int[] arr_v1) {
        if(Nat.shiftUpBit(5, arr_v, 0, arr_v1) != 0 || arr_v1[4] == -1 && (Nat160.gte(arr_v1, SecP160R1Field.P))) {
            Nat.addWordTo(5, 0x80000001, arr_v1);
        }
    }
}

