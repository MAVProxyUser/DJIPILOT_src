package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.raw.Nat320;
import org.bouncycastle.math.raw.Nat;

public class SecT283Field {
    private static final long M27;
    private static final long M57;
    private static final long[] ROOT_Z;

    static {
    }

    public static void add(long[] arr_v, long[] arr_v1, long[] arr_v2) {
        arr_v2[0] = arr_v[0] ^ arr_v1[0];
        arr_v2[1] = arr_v[1] ^ arr_v1[1];
        arr_v2[2] = arr_v[2] ^ arr_v1[2];
        arr_v2[3] = arr_v[3] ^ arr_v1[3];
        arr_v2[4] = arr_v1[4] ^ arr_v[4];
    }

    public static void addExt(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void addOne(long[] arr_v, long[] arr_v1) {
    }

    public static long[] fromBigInteger(BigInteger bigInteger0) {
    }

    protected static void implCompactExt(long[] arr_v) {
    }

    protected static void implExpand(long[] arr_v, long[] arr_v1) {
    }

    protected static void implMultiply(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    protected static void implMulw(long v, long v1, long[] arr_v, int v2) {
    }

    protected static void implSquare(long[] arr_v, long[] arr_v1) {
    }

    public static void invert(long[] arr_v, long[] arr_v1) {
    }

    public static void multiply(long[] arr_v, long[] arr_v1, long[] arr_v2) {
        long[] arr_v3 = Nat320.createExt64();
        SecT283Field.implMultiply(arr_v, arr_v1, arr_v3);
        SecT283Field.reduce(arr_v3, arr_v2);
    }

    public static void multiplyAddToExt(long[] arr_v, long[] arr_v1, long[] arr_v2) {
        long[] arr_v3 = Nat320.createExt64();
        SecT283Field.implMultiply(arr_v, arr_v1, arr_v3);
        SecT283Field.addExt(arr_v2, arr_v3, arr_v2);
    }

    public static void reduce(long[] arr_v, long[] arr_v1) {
    }

    public static void reduce37(long[] arr_v, int v) {
    }

    public static void sqrt(long[] arr_v, long[] arr_v1) {
    }

    public static void square(long[] arr_v, long[] arr_v1) {
        long[] arr_v2 = Nat.create64(9);
        SecT283Field.implSquare(arr_v, arr_v2);
        SecT283Field.reduce(arr_v2, arr_v1);
    }

    public static void squareAddToExt(long[] arr_v, long[] arr_v1) {
        long[] arr_v2 = Nat.create64(9);
        SecT283Field.implSquare(arr_v, arr_v2);
        SecT283Field.addExt(arr_v1, arr_v2, arr_v1);
    }

    public static void squareN(long[] arr_v, int v, long[] arr_v1) {
        long[] arr_v2 = Nat.create64(9);
        SecT283Field.implSquare(arr_v, arr_v2);
        while(true) {
            SecT283Field.reduce(arr_v2, arr_v1);
            --v;
            if(v <= 0) {
                return;
            }
            SecT283Field.implSquare(arr_v1, arr_v2);
        }
    }

    public static int trace(long[] arr_v) {
        return ((int)(arr_v[0] ^ arr_v[4] >>> 15)) & 1;
    }
}

