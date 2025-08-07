package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.raw.Nat192;
import org.bouncycastle.math.raw.Nat;

public class SecP192K1Field {
    static final int[] P;
    private static final int P5;
    static final int[] PExt;
    private static final int PExt11;
    private static final int[] PExtInv;
    private static final int PInv33;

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
        int[] arr_v3 = Nat192.createExt();
        Nat192.mul(arr_v, arr_v1, arr_v3);
        SecP192K1Field.reduce(arr_v3, arr_v2);
    }

    public static void multiplyAddToExt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void negate(int[] arr_v, int[] arr_v1) {
        if(Nat192.isZero(arr_v)) {
            Nat192.zero(arr_v1);
            return;
        }
        Nat192.sub(SecP192K1Field.P, arr_v, arr_v1);
    }

    public static void reduce(int[] arr_v, int[] arr_v1) {
        if(Nat192.mul33DWordAdd(4553, Nat192.mul33Add(4553, arr_v, 6, arr_v, 0, arr_v1, 0), arr_v1, 0) != 0 || arr_v1[5] == -1 && (Nat192.gte(arr_v1, SecP192K1Field.P))) {
            Nat.add33To(6, 4553, arr_v1);
        }
    }

    public static void reduce32(int v, int[] arr_v) {
    }

    public static void square(int[] arr_v, int[] arr_v1) {
    }

    public static void squareN(int[] arr_v, int v, int[] arr_v1) {
    }

    public static void subtract(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void subtractExt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
        if(Nat.sub(12, arr_v, arr_v1, arr_v2) != 0 && Nat.subFrom(SecP192K1Field.PExtInv.length, SecP192K1Field.PExtInv, arr_v2) != 0) {
            Nat.decAt(12, arr_v2, SecP192K1Field.PExtInv.length);
        }
    }

    public static void twice(int[] arr_v, int[] arr_v1) {
    }
}

