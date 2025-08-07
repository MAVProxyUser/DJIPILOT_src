package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.raw.Interleave;
import org.bouncycastle.math.raw.Nat;

public class SecT571Field {
    private static final long M59;
    private static final long RM;
    private static final long[] ROOT_Z;

    static {
        SecT571Field.ROOT_Z = new long[]{0x2BE1195F08CAFB99L, 0x95F08CAF84657C23L, 0xCAF84657C232BE11L, 0x657C232BE1195F08L, 0xF84657C2308CAF84L, 0x7C232BE1195F08CAL, 0xBE1195F08CAF8465L, 0x5F08CAF84657C232L, 541669439031730457L};
    }

    private static void add(long[] arr_v, int v, long[] arr_v1, int v1, long[] arr_v2, int v2) {
    }

    public static void add(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    private static void addBothTo(long[] arr_v, int v, long[] arr_v1, int v1, long[] arr_v2, int v2) {
    }

    public static void addBothTo(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void addExt(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void addOne(long[] arr_v, long[] arr_v1) {
    }

    public static long[] fromBigInteger(BigInteger bigInteger0) {
    }

    protected static void implMultiply(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    protected static void implMultiplyPrecomp(long[] arr_v, long[] arr_v1, long[] arr_v2) {
        for(int v1 = 56; v1 >= 0; v1 += -8) {
            for(int v2 = 1; v2 < 9; v2 += 2) {
                int v3 = (int)(arr_v[v2] >>> v1);
                SecT571Field.addBothTo(arr_v1, (v3 & 15) * 9, arr_v1, ((v3 >>> 4 & 15) + 16) * 9, arr_v2, v2 - 1);
            }
            Nat.shiftUpBits64(16, arr_v2, 0, 8, 0L);
        }
        for(int v = 56; v >= 0; v += -8) {
            for(int v4 = 0; v4 < 9; v4 += 2) {
                int v5 = (int)(arr_v[v4] >>> v);
                SecT571Field.addBothTo(arr_v1, (v5 & 15) * 9, arr_v1, ((v5 >>> 4 & 15) + 16) * 9, arr_v2, v4);
            }
            if(v > 0) {
                Nat.shiftUpBits64(18, arr_v2, 0, 8, 0L);
            }
        }
    }

    protected static void implMulwAcc(long[] arr_v, long v, long[] arr_v1, int v1) {
    }

    protected static void implSquare(long[] arr_v, long[] arr_v1) {
        for(int v = 0; v < 9; ++v) {
            Interleave.expand64To128(arr_v[v], arr_v1, v << 1);
        }
    }

    public static void invert(long[] arr_v, long[] arr_v1) {
    }

    public static void multiply(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void multiplyAddToExt(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void multiplyPrecomp(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static void multiplyPrecompAddToExt(long[] arr_v, long[] arr_v1, long[] arr_v2) {
    }

    public static long[] precompMultiplicand(long[] arr_v) {
    }

    public static void reduce(long[] arr_v, long[] arr_v1) {
    }

    public static void reduce5(long[] arr_v, int v) {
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

