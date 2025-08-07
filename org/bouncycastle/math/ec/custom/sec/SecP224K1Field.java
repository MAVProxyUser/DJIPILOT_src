package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.raw.Nat224;
import org.bouncycastle.math.raw.Nat;

public class SecP224K1Field {
    static final int[] P;
    private static final int P6;
    static final int[] PExt;
    private static final int PExt13;
    private static final int[] PExtInv;
    private static final int PInv33;

    static {
    }

    public static void add(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void addExt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
        if((Nat.add(14, arr_v, arr_v1, arr_v2) != 0 || arr_v2[13] == -1 && (Nat.gte(14, arr_v2, SecP224K1Field.PExt))) && Nat.addTo(SecP224K1Field.PExtInv.length, SecP224K1Field.PExtInv, arr_v2) != 0) {
            Nat.incAt(14, arr_v2, SecP224K1Field.PExtInv.length);
        }
    }

    public static void addOne(int[] arr_v, int[] arr_v1) {
    }

    public static int[] fromBigInteger(BigInteger bigInteger0) {
        int[] arr_v = Nat224.fromBigInteger(bigInteger0);
        if(arr_v[6] == -1 && (Nat224.gte(arr_v, SecP224K1Field.P))) {
            Nat.add33To(7, 6803, arr_v);
        }
        return arr_v;
    }

    public static void half(int[] arr_v, int[] arr_v1) {
        if((arr_v[0] & 1) == 0) {
            Nat.shiftDownBit(7, arr_v, 0, arr_v1);
            return;
        }
        Nat.shiftDownBit(7, arr_v1, Nat224.add(arr_v, SecP224K1Field.P, arr_v1));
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
        int[] arr_v2 = Nat224.createExt();
        Nat224.square(arr_v, arr_v2);
        SecP224K1Field.reduce(arr_v2, arr_v1);
    }

    public static void squareN(int[] arr_v, int v, int[] arr_v1) {
    }

    public static void subtract(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void subtractExt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static void twice(int[] arr_v, int[] arr_v1) {
    }
}

