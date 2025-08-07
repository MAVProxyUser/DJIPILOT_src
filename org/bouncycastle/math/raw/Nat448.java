package org.bouncycastle.math.raw;

import java.math.BigInteger;

public abstract class Nat448 {
    public static void copy64(long[] arr_v, long[] arr_v1) {
    }

    public static long[] create64() {
    }

    public static long[] createExt64() {
        return new long[14];
    }

    public static boolean eq64(long[] arr_v, long[] arr_v1) {
    }

    public static long[] fromBigInteger64(BigInteger bigInteger0) {
        if(bigInteger0.signum() >= 0 && bigInteger0.bitLength() <= 0x1C0) {
            long[] arr_v = Nat448.create64();
            for(int v = 0; bigInteger0.signum() != 0; ++v) {
                arr_v[v] = bigInteger0.longValue();
                bigInteger0 = bigInteger0.shiftRight(0x40);
            }
            return arr_v;
        }
        throw new IllegalArgumentException();
    }

    public static boolean isOne64(long[] arr_v) {
    }

    public static boolean isZero64(long[] arr_v) {
    }

    public static BigInteger toBigInteger64(long[] arr_v) {
    }
}

