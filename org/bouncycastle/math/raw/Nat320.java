package org.bouncycastle.math.raw;

import java.math.BigInteger;

public abstract class Nat320 {
    public static void copy64(long[] arr_v, long[] arr_v1) {
    }

    public static long[] create64() {
    }

    public static long[] createExt64() {
    }

    public static boolean eq64(long[] arr_v, long[] arr_v1) {
        for(int v = 4; v >= 0; --v) {
            if(arr_v[v] != arr_v1[v]) {
                return false;
            }
        }
        return true;
    }

    public static long[] fromBigInteger64(BigInteger bigInteger0) {
    }

    public static boolean isOne64(long[] arr_v) {
    }

    public static boolean isZero64(long[] arr_v) {
    }

    public static BigInteger toBigInteger64(long[] arr_v) {
    }
}

