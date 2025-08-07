package org.bouncycastle.math.raw;

import java.math.BigInteger;

public abstract class Nat {
    private static final long M;

    public static int add(int v, int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int add33At(int v, int v1, int[] arr_v, int v2) {
    }

    public static int add33At(int v, int v1, int[] arr_v, int v2, int v3) {
    }

    public static int add33To(int v, int v1, int[] arr_v) {
    }

    public static int add33To(int v, int v1, int[] arr_v, int v2) {
    }

    public static int addBothTo(int v, int[] arr_v, int v1, int[] arr_v1, int v2, int[] arr_v2, int v3) {
    }

    public static int addBothTo(int v, int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int addDWordAt(int v, long v1, int[] arr_v, int v2) {
    }

    public static int addDWordAt(int v, long v1, int[] arr_v, int v2, int v3) {
    }

    public static int addDWordTo(int v, long v1, int[] arr_v) {
    }

    public static int addDWordTo(int v, long v1, int[] arr_v, int v2) {
    }

    public static int addTo(int v, int[] arr_v, int v1, int[] arr_v1, int v2) {
        long v3 = 0L;
        for(int v4 = 0; v4 < v; ++v4) {
            int v5 = v2 + v4;
            long v6 = v3 + ((((long)arr_v[v1 + v4]) & 0xFFFFFFFFL) + (0xFFFFFFFFL & ((long)arr_v1[v5])));
            arr_v1[v5] = (int)v6;
            v3 = v6 >>> 0x20;
        }
        return (int)v3;
    }

    public static int addTo(int v, int[] arr_v, int[] arr_v1) {
    }

    public static int addWordAt(int v, int v1, int[] arr_v, int v2) {
    }

    public static int addWordAt(int v, int v1, int[] arr_v, int v2, int v3) {
    }

    public static int addWordTo(int v, int v1, int[] arr_v) {
    }

    public static int addWordTo(int v, int v1, int[] arr_v, int v2) {
    }

    public static void copy(int v, int[] arr_v, int[] arr_v1) {
    }

    public static int[] copy(int v, int[] arr_v) {
    }

    public static int[] create(int v) {
    }

    public static long[] create64(int v) {
    }

    public static int dec(int v, int[] arr_v) {
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = arr_v[v1] - 1;
            arr_v[v1] = v2;
            if(v2 != -1) {
                return 0;
            }
        }
        return -1;
    }

    public static int dec(int v, int[] arr_v, int[] arr_v1) {
    }

    public static int decAt(int v, int[] arr_v, int v1) {
    }

    public static int decAt(int v, int[] arr_v, int v1, int v2) {
    }

    public static boolean eq(int v, int[] arr_v, int[] arr_v1) {
        for(int v1 = v - 1; v1 >= 0; --v1) {
            if(arr_v[v1] != arr_v1[v1]) {
                return false;
            }
        }
        return true;
    }

    public static int[] fromBigInteger(int v, BigInteger bigInteger0) {
        if(bigInteger0.signum() >= 0 && bigInteger0.bitLength() <= v) {
            int[] arr_v = Nat.create(v + 0x1F >> 5);
            for(int v1 = 0; bigInteger0.signum() != 0; ++v1) {
                arr_v[v1] = bigInteger0.intValue();
                bigInteger0 = bigInteger0.shiftRight(0x20);
            }
            return arr_v;
        }
        throw new IllegalArgumentException();
    }

    public static int getBit(int[] arr_v, int v) {
        if(v == 0) {
            return arr_v[0] & 1;
        }
        return v >> 5 < 0 || v >> 5 >= arr_v.length ? 0 : arr_v[v >> 5] >>> (v & 0x1F) & 1;
    }

    public static boolean gte(int v, int[] arr_v, int[] arr_v1) {
        for(int v1 = v - 1; v1 >= 0; --v1) {
            int v2 = arr_v[v1] ^ 0x80000000;
            int v3 = 0x80000000 ^ arr_v1[v1];
            if(v2 < v3) {
                return false;
            }
            if(v2 > v3) {
                return true;
            }
        }
        return true;
    }

    public static int inc(int v, int[] arr_v) {
    }

    public static int inc(int v, int[] arr_v, int[] arr_v1) {
    }

    public static int incAt(int v, int[] arr_v, int v1) {
    }

    public static int incAt(int v, int[] arr_v, int v1, int v2) {
        while(v2 < v) {
            int v3 = v1 + v2;
            int v4 = arr_v[v3] + 1;
            arr_v[v3] = v4;
            if(v4 != 0) {
                return 0;
            }
            ++v2;
        }
        return 1;
    }

    public static boolean isOne(int v, int[] arr_v) {
    }

    public static boolean isZero(int v, int[] arr_v) {
    }

    public static void mul(int v, int[] arr_v, int v1, int[] arr_v1, int v2, int[] arr_v2, int v3) {
    }

    public static void mul(int v, int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int mul31BothAdd(int v, int v1, int[] arr_v, int v2, int[] arr_v1, int[] arr_v2, int v3) {
    }

    public static int mulAddTo(int v, int[] arr_v, int v1, int[] arr_v1, int v2, int[] arr_v2, int v3) {
    }

    public static int mulAddTo(int v, int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int mulWord(int v, int v1, int[] arr_v, int v2, int[] arr_v1, int v3) {
    }

    public static int mulWord(int v, int v1, int[] arr_v, int[] arr_v1) {
    }

    public static int mulWordAddTo(int v, int v1, int[] arr_v, int v2, int[] arr_v1, int v3) {
    }

    public static int mulWordDwordAddAt(int v, int v1, long v2, int[] arr_v, int v3) {
        long v4 = (v2 & 0xFFFFFFFFL) * (((long)v1) & 0xFFFFFFFFL) + (((long)arr_v[v3]) & 0xFFFFFFFFL);
        arr_v[v3] = (int)v4;
        long v5 = (v4 >>> 0x20) + ((((long)v1) & 0xFFFFFFFFL) * (v2 >>> 0x20) + (((long)arr_v[v3 + 1]) & 0xFFFFFFFFL));
        arr_v[v3 + 1] = (int)v5;
        long v6 = (v5 >>> 0x20) + (((long)arr_v[v3 + 2]) & 0xFFFFFFFFL);
        arr_v[v3 + 2] = (int)v6;
        return v6 >>> 0x20 == 0L ? 0 : Nat.incAt(v, arr_v, v3 + 3);
    }

    public static int shiftDownBit(int v, int[] arr_v, int v1) {
    }

    public static int shiftDownBit(int v, int[] arr_v, int v1, int v2) {
    }

    public static int shiftDownBit(int v, int[] arr_v, int v1, int v2, int[] arr_v1, int v3) {
    }

    public static int shiftDownBit(int v, int[] arr_v, int v1, int[] arr_v1) {
    }

    public static int shiftDownBits(int v, int[] arr_v, int v1, int v2) {
    }

    public static int shiftDownBits(int v, int[] arr_v, int v1, int v2, int v3) {
    }

    public static int shiftDownBits(int v, int[] arr_v, int v1, int v2, int v3, int[] arr_v1, int v4) {
    }

    public static int shiftDownBits(int v, int[] arr_v, int v1, int v2, int[] arr_v1) {
        while(true) {
            --v;
            if(v < 0) {
                break;
            }
            int v3 = arr_v[v];
            arr_v1[v] = v2 << -v1 | v3 >>> v1;
            v2 = v3;
        }
        return v2 << -v1;
    }

    public static int shiftDownWord(int v, int[] arr_v, int v1) {
    }

    public static int shiftUpBit(int v, int[] arr_v, int v1) {
    }

    public static int shiftUpBit(int v, int[] arr_v, int v1, int v2) {
        int v3 = 0;
        while(v3 < v) {
            int v4 = v1 + v3;
            int v5 = arr_v[v4];
            arr_v[v4] = v2 >>> 0x1F | v5 << 1;
            ++v3;
            v2 = v5;
        }
        return v2 >>> 0x1F;
    }

    public static int shiftUpBit(int v, int[] arr_v, int v1, int v2, int[] arr_v1, int v3) {
    }

    public static int shiftUpBit(int v, int[] arr_v, int v1, int[] arr_v1) {
    }

    public static long shiftUpBit64(int v, long[] arr_v, int v1, long v2, long[] arr_v1, int v3) {
    }

    public static int shiftUpBits(int v, int[] arr_v, int v1, int v2) {
    }

    public static int shiftUpBits(int v, int[] arr_v, int v1, int v2, int v3) {
    }

    public static int shiftUpBits(int v, int[] arr_v, int v1, int v2, int v3, int[] arr_v1, int v4) {
    }

    public static int shiftUpBits(int v, int[] arr_v, int v1, int v2, int[] arr_v1) {
    }

    public static long shiftUpBits64(int v, long[] arr_v, int v1, int v2, long v3) {
        int v4 = 0;
        while(v4 < v) {
            int v5 = v1 + v4;
            long v6 = arr_v[v5];
            arr_v[v5] = v3 >>> -v2 | v6 << v2;
            ++v4;
            v3 = v6;
        }
        return v3 >>> -v2;
    }

    public static long shiftUpBits64(int v, long[] arr_v, int v1, int v2, long v3, long[] arr_v1, int v4) {
    }

    public static void square(int v, int[] arr_v, int v1, int[] arr_v1, int v2) {
    }

    public static void square(int v, int[] arr_v, int[] arr_v1) {
    }

    public static int squareWordAdd(int[] arr_v, int v, int v1, int[] arr_v1, int v2) {
    }

    public static int squareWordAdd(int[] arr_v, int v, int[] arr_v1) {
    }

    public static int sub(int v, int[] arr_v, int v1, int[] arr_v1, int v2, int[] arr_v2, int v3) {
    }

    public static int sub(int v, int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int sub33At(int v, int v1, int[] arr_v, int v2) {
        long v3 = (((long)arr_v[v2]) & 0xFFFFFFFFL) - (((long)v1) & 0xFFFFFFFFL);
        arr_v[v2] = (int)v3;
        long v4 = (v3 >> 0x20) + ((0xFFFFFFFFL & ((long)arr_v[v2 + 1])) - 1L);
        arr_v[v2 + 1] = (int)v4;
        return v4 >> 0x20 == 0L ? 0 : Nat.decAt(v, arr_v, v2 + 2);
    }

    public static int sub33At(int v, int v1, int[] arr_v, int v2, int v3) {
    }

    public static int sub33From(int v, int v1, int[] arr_v) {
        long v2 = (((long)arr_v[0]) & 0xFFFFFFFFL) - (((long)v1) & 0xFFFFFFFFL);
        arr_v[0] = (int)v2;
        long v3 = (v2 >> 0x20) + ((0xFFFFFFFFL & ((long)arr_v[1])) - 1L);
        arr_v[1] = (int)v3;
        return v3 >> 0x20 == 0L ? 0 : Nat.decAt(v, arr_v, 2);
    }

    public static int sub33From(int v, int v1, int[] arr_v, int v2) {
    }

    public static int subBothFrom(int v, int[] arr_v, int v1, int[] arr_v1, int v2, int[] arr_v2, int v3) {
    }

    public static int subBothFrom(int v, int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int subDWordAt(int v, long v1, int[] arr_v, int v2) {
        long v3 = (((long)arr_v[v2]) & 0xFFFFFFFFL) - (v1 & 0xFFFFFFFFL);
        arr_v[v2] = (int)v3;
        long v4 = (v3 >> 0x20) + ((0xFFFFFFFFL & ((long)arr_v[v2 + 1])) - (v1 >>> 0x20));
        arr_v[v2 + 1] = (int)v4;
        return v4 >> 0x20 == 0L ? 0 : Nat.decAt(v, arr_v, v2 + 2);
    }

    public static int subDWordAt(int v, long v1, int[] arr_v, int v2, int v3) {
        int v4 = v2 + v3;
        long v5 = (((long)arr_v[v4]) & 0xFFFFFFFFL) - (v1 & 0xFFFFFFFFL);
        arr_v[v4] = (int)v5;
        long v6 = (v5 >> 0x20) + ((0xFFFFFFFFL & ((long)arr_v[v4 + 1])) - (v1 >>> 0x20));
        arr_v[v4 + 1] = (int)v6;
        return v6 >> 0x20 == 0L ? 0 : Nat.decAt(v, arr_v, v2, v3 + 2);
    }

    public static int subDWordFrom(int v, long v1, int[] arr_v) {
    }

    public static int subDWordFrom(int v, long v1, int[] arr_v, int v2) {
    }

    public static int subFrom(int v, int[] arr_v, int v1, int[] arr_v1, int v2) {
    }

    public static int subFrom(int v, int[] arr_v, int[] arr_v1) {
    }

    public static int subWordAt(int v, int v1, int[] arr_v, int v2) {
    }

    public static int subWordAt(int v, int v1, int[] arr_v, int v2, int v3) {
    }

    public static int subWordFrom(int v, int v1, int[] arr_v) {
    }

    public static int subWordFrom(int v, int v1, int[] arr_v, int v2) {
    }

    public static BigInteger toBigInteger(int v, int[] arr_v) {
    }

    public static void zero(int v, int[] arr_v) {
        for(int v1 = 0; v1 < v; ++v1) {
            arr_v[v1] = 0;
        }
    }

    public static void zero64(int v, long[] arr_v) {
    }
}

