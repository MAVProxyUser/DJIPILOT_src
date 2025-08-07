package org.bouncycastle.math.ec.custom.djb;

import java.math.BigInteger;
import org.bouncycastle.math.raw.Nat256;
import org.bouncycastle.math.raw.Nat;

public class Curve25519Field {
    private static final long M;
    static final int[] P;
    private static final int P7;
    private static final int[] PExt;
    private static final int PInv;

    static {
    }

    public static void add(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void addExt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
        Nat.add(16, arr_v, arr_v1, arr_v2);
        if(Nat.gte(16, arr_v2, Curve25519Field.PExt)) {
            Curve25519Field.subPExtFrom(arr_v2);
        }
    }

    public static void addOne(int[] arr_v, int[] arr_v1) {
        Nat.inc(8, arr_v, arr_v1);
        if(Nat256.gte(arr_v1, Curve25519Field.P)) {
            Curve25519Field.subPFrom(arr_v1);
        }
    }

    private static int addPExtTo(int[] arr_v) {
    }

    private static int addPTo(int[] arr_v) {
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
        int v = arr_v[7];
        Nat.shiftUpBit(8, arr_v, 8, v, arr_v1, 0);
        int v1 = (Nat256.mulByWordAddTo(19, arr_v, arr_v1) << 1) + ((arr_v1[7] >>> 0x1F) - (v >>> 0x1F));
        arr_v1[7] = (arr_v1[7] & 0x7FFFFFFF) + Nat.addWordTo(7, v1 * 19, arr_v1);
        if(Nat256.gte(arr_v1, Curve25519Field.P)) {
            Curve25519Field.subPFrom(arr_v1);
        }
    }

    public static void reduce27(int v, int[] arr_v) {
    }

    public static void square(int[] arr_v, int[] arr_v1) {
    }

    public static void squareN(int[] arr_v, int v, int[] arr_v1) {
    }

    private static int subPExtFrom(int[] arr_v) {
    }

    private static int subPFrom(int[] arr_v) {
    }

    public static void subtract(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void subtractExt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void twice(int[] arr_v, int[] arr_v1) {
    }
}

