package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.raw.Nat192;

public class SecT131Field {
    private static final long M03;
    private static final long M44;
    private static final long[] ROOT_Z;

    static {
        SecT131Field.ROOT_Z = new long[]{0x26BC4D789AF13523L, 0x26BC4D789AF135E2L, 6L};
    }

    public static void add(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void addExt(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void addOne(long[] arr_v, long[] arr_v1) {
        arr_v1[0] = arr_v[0] ^ 1L;
        arr_v1[1] = arr_v[1];
        arr_v1[2] = arr_v[2];
    }

    public static long[] fromBigInteger(BigInteger bigInteger0) {
    }

    protected static void implCompactExt(long[] arr_v) {
    }

    protected static void implMultiply(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    protected static void implMulw(long v, long v1, long[] arr_v, int v2) {
    }

    protected static void implSquare(long[] arr_v, long[] arr_v1) {
    }

    public static void invert(long[] arr_v, long[] arr_v1) {
        if(!Nat192.isZero64(arr_v)) {
            long[] arr_v2 = Nat192.create64();
            long[] arr_v3 = Nat192.create64();
            SecT131Field.square(arr_v, arr_v2);
            SecT131Field.multiply(arr_v2, arr_v, arr_v2);
            SecT131Field.squareN(arr_v2, 2, arr_v3);
            SecT131Field.multiply(arr_v3, arr_v2, arr_v3);
            SecT131Field.squareN(arr_v3, 4, arr_v2);
            SecT131Field.multiply(arr_v2, arr_v3, arr_v2);
            SecT131Field.squareN(arr_v2, 8, arr_v3);
            SecT131Field.multiply(arr_v3, arr_v2, arr_v3);
            SecT131Field.squareN(arr_v3, 16, arr_v2);
            SecT131Field.multiply(arr_v2, arr_v3, arr_v2);
            SecT131Field.squareN(arr_v2, 0x20, arr_v3);
            SecT131Field.multiply(arr_v3, arr_v2, arr_v3);
            SecT131Field.square(arr_v3, arr_v3);
            SecT131Field.multiply(arr_v3, arr_v, arr_v3);
            SecT131Field.squareN(arr_v3, 65, arr_v2);
            SecT131Field.multiply(arr_v2, arr_v3, arr_v2);
            SecT131Field.square(arr_v2, arr_v1);
            return;
        }
        throw new IllegalStateException();
    }

    public static void multiply(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void multiplyAddToExt(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void reduce(long[] arr_v, long[] arr_v1) {
    }

    public static void reduce61(long[] arr_v, int v) {
    }

    public static void sqrt(long[] arr_v, long[] arr_v1) {
    }

    public static void square(long[] arr_v, long[] arr_v1) {
    }

    public static void squareAddToExt(long[] arr_v, long[] arr_v1) {
    }

    public static void squareN(long[] arr_v, int v, long[] arr_v1) {
    }

    public static int trace(long[] arr_v) {
    }
}

