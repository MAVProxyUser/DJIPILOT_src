package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.util.Arrays;

class LongArray implements Cloneable {
    private static final short[] INTERLEAVE2_TABLE;
    private static final int[] INTERLEAVE3_TABLE;
    private static final int[] INTERLEAVE4_TABLE;
    private static final int[] INTERLEAVE5_TABLE;
    private static final long[] INTERLEAVE7_TABLE;
    private static final String ZEROES;
    static final byte[] bitLengths;
    private long[] m_ints;

    static {
    }

    public LongArray(int v) {
    }

    public LongArray(BigInteger bigInteger0) {
    }

    public LongArray(long[] arr_v) {
        this.m_ints = arr_v;
    }

    public LongArray(long[] arr_v, int v, int v1) {
        if(v == 0 && v1 == arr_v.length) {
            this.m_ints = arr_v;
            return;
        }
        this.m_ints = new long[v1];
        System.arraycopy(arr_v, v, this.m_ints, 0, v1);
    }

    private static void add(long[] arr_v, int v, long[] arr_v1, int v1, int v2) {
    }

    private static void add(long[] arr_v, int v, long[] arr_v1, int v1, long[] arr_v2, int v2, int v3) {
    }

    private static void addBoth(long[] arr_v, int v, long[] arr_v1, int v1, long[] arr_v2, int v2, int v3) {
        for(int v4 = 0; v4 < v3; ++v4) {
            int v5 = v + v4;
            arr_v[v5] ^= arr_v1[v1 + v4] ^ arr_v2[v2 + v4];
        }
    }

    public LongArray addOne() {
    }

    private void addShiftedByBitsSafe(LongArray longArray0, int v, int v1) {
    }

    public void addShiftedByWords(LongArray longArray0, int v) {
    }

    private static long addShiftedDown(long[] arr_v, int v, long[] arr_v1, int v1, int v2, int v3) {
        long v4;
        for(v4 = 0L; true; v4 = v5 << 0x40 - v3) {
            --v2;
            if(v2 < 0) {
                return v4;
            }
            long v5 = arr_v1[v1 + v2];
            int v6 = v + v2;
            arr_v[v6] ^= v4 | v5 >>> v3;
        }
        return v4;
    }

    private static long addShiftedUp(long[] arr_v, int v, long[] arr_v1, int v1, int v2, int v3) {
    }

    private static int bitLength(long v) {
    }

    @Override
    public Object clone() {
    }

    public int degree() {
    }

    private int degreeFrom(int v) {
    }

    private static void distribute(long[] arr_v, int v, int v1, int v2, int v3) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    private static void flipBit(long[] arr_v, int v, int v1) {
        int v2 = v + (v1 >>> 6);
        arr_v[v2] ^= 1L << (v1 & 0x3F);
    }

    private static void flipVector(long[] arr_v, int v, long[] arr_v1, int v1, int v2, int v3) {
    }

    private static void flipWord(long[] arr_v, int v, int v1, long v2) {
    }

    public int getLength() {
    }

    public int getUsedLength() {
    }

    public int getUsedLengthFrom(int v) {
        long[] arr_v = this.m_ints;
        int v1 = Math.min(v, arr_v.length);
        if(v1 < 1) {
            return 0;
        }
        if(arr_v[0] != 0L) {
            do {
                --v1;
            }
            while(arr_v[v1] == 0L);
            return v1 + 1;
        }
        do {
            --v1;
            if(arr_v[v1] != 0L) {
                return v1 + 1;
            }
        }
        while(v1 > 0);
        return 0;
    }

    @Override
    public int hashCode() {
    }

    private static void interleave(long[] arr_v, int v, long[] arr_v1, int v1, int v2, int v3) {
    }

    private static long interleave2_32to64(int v) {
    }

    private static long interleave2_n(long v, int v1) {
        while(v1 > 1) {
            v1 += -2;
            v = LongArray.interleave4_16to64(((int)(v >>> 0x30)) & 0xFFFF) << 3 | (LongArray.interleave4_16to64(((int)(v >>> 16)) & 0xFFFF) << 1 | LongArray.interleave4_16to64(((int)v) & 0xFFFF) | LongArray.interleave4_16to64(((int)(v >>> 0x20)) & 0xFFFF) << 2);
        }
        return v1 <= 0 ? v : LongArray.interleave2_32to64(((int)(v >>> 0x20))) << 1 | LongArray.interleave2_32to64(((int)v));
    }

    private static void interleave2_n(long[] arr_v, int v, long[] arr_v1, int v1, int v2, int v3) {
    }

    private static long interleave3(long v) {
    }

    private static void interleave3(long[] arr_v, int v, long[] arr_v1, int v1, int v2) {
        for(int v3 = 0; v3 < v2; ++v3) {
            arr_v1[v1 + v3] = LongArray.interleave3(arr_v[v + v3]);
        }
    }

    private static long interleave3_13to65(int v) {
    }

    private static long interleave3_21to63(int v) {
        return ((long)LongArray.INTERLEAVE3_TABLE[v & 0x7F]) & 0xFFFFFFFFL | ((((long)LongArray.INTERLEAVE3_TABLE[v >>> 14]) & 0xFFFFFFFFL) << 42 | (((long)LongArray.INTERLEAVE3_TABLE[v >>> 7 & 0x7F]) & 0xFFFFFFFFL) << 21);
    }

    private static long interleave4_16to64(int v) {
    }

    private static long interleave5(long v) {
    }

    private static void interleave5(long[] arr_v, int v, long[] arr_v1, int v1, int v2) {
    }

    private static long interleave7(long v) {
    }

    private static void interleave7(long[] arr_v, int v, long[] arr_v1, int v1, int v2) {
    }

    public boolean isOne() {
    }

    public boolean isZero() {
    }

    public LongArray modInverse(int v, int[] arr_v) {
        int v1 = this.degree();
        switch(v1) {
            case 0: {
                throw new IllegalStateException();
            }
            case 1: {
                return this;
            }
            default: {
                LongArray longArray0 = (LongArray)this.clone();
                int v2 = v + 0x3F >>> 6;
                LongArray longArray1 = new LongArray(v2);
                LongArray.reduceBit(longArray1.m_ints, 0, v, v, arr_v);
                LongArray longArray2 = new LongArray(v2);
                longArray2.m_ints[0] = 1L;
                LongArray longArray3 = new LongArray(v2);
                int[] arr_v1 = {v1, v + 1};
                LongArray[] arr_longArray = {longArray0, longArray1};
                int[] arr_v2 = {1, 0};
                LongArray[] arr_longArray1 = {longArray2, longArray3};
                int v3 = arr_v1[1] - arr_v1[0];
                int v4 = arr_v2[1];
                int v5 = arr_v1[1];
                int v6 = 1;
                while(true) {
                    if(v3 < 0) {
                        v3 = -v3;
                        arr_v1[v6] = v5;
                        arr_v2[v6] = v4;
                        v6 = 1 - v6;
                        v5 = arr_v1[v6];
                        v4 = arr_v2[v6];
                    }
                    arr_longArray[v6].addShiftedByBitsSafe(arr_longArray[1 - v6], arr_v1[1 - v6], v3);
                    int v7 = arr_longArray[v6].degreeFrom(v5);
                    if(v7 == 0) {
                        break;
                    }
                    int v8 = arr_v2[1 - v6];
                    arr_longArray1[v6].addShiftedByBitsSafe(arr_longArray1[1 - v6], v8, v3);
                    int v9 = v8 + v3;
                    if(v9 > v4) {
                        v4 = v9;
                    }
                    else if(v9 == v4) {
                        v4 = arr_longArray1[v6].degreeFrom(v4);
                    }
                    v3 += v7 - v5;
                    v5 = v7;
                }
                return arr_longArray1[1 - v6];
            }
        }
    }

    public LongArray modMultiply(LongArray longArray0, int v, int[] arr_v) {
    }

    public LongArray modMultiplyAlt(LongArray longArray0, int v, int[] arr_v) {
    }

    public LongArray modMultiplyLD(LongArray longArray0, int v, int[] arr_v) {
    }

    public LongArray modReduce(int v, int[] arr_v) {
        long[] arr_v1 = Arrays.clone(this.m_ints);
        return new LongArray(arr_v1, 0, LongArray.reduceInPlace(arr_v1, 0, arr_v1.length, v, arr_v));
    }

    public LongArray modSquare(int v, int[] arr_v) {
    }

    public LongArray modSquareN(int v, int v1, int[] arr_v) {
    }

    public LongArray multiply(LongArray longArray0, int v, int[] arr_v) {
    }

    private static void multiplyWord(long v, long[] arr_v, int v1, long[] arr_v1, int v2) {
    }

    public void reduce(int v, int[] arr_v) {
    }

    private static void reduceBit(long[] arr_v, int v, int v1, int v2, int[] arr_v1) {
    }

    private static void reduceBitWise(long[] arr_v, int v, int v1, int v2, int[] arr_v1) {
    }

    private static int reduceInPlace(long[] arr_v, int v, int v1, int v2, int[] arr_v1) {
    }

    private static LongArray reduceResult(long[] arr_v, int v, int v1, int v2, int[] arr_v1) {
        return new LongArray(arr_v, v, LongArray.reduceInPlace(arr_v, v, v1, v2, arr_v1));
    }

    private static void reduceVectorWise(long[] arr_v, int v, int v1, int v2, int v3, int[] arr_v1) {
    }

    private static void reduceWord(long[] arr_v, int v, int v1, long v2, int v3, int[] arr_v1) {
    }

    private static void reduceWordWise(long[] arr_v, int v, int v1, int v2, int v3, int[] arr_v1) {
    }

    private long[] resizedInts(int v) {
    }

    private static long shiftUp(long[] arr_v, int v, int v1, int v2) {
    }

    private static long shiftUp(long[] arr_v, int v, long[] arr_v1, int v1, int v2, int v3) {
    }

    public LongArray square(int v, int[] arr_v) {
    }

    private static void squareInPlace(long[] arr_v, int v, int v1, int[] arr_v1) {
    }

    private static boolean testBit(long[] arr_v, int v, int v1) {
        return (arr_v[v + (v1 >>> 6)] & 1L << (v1 & 0x3F)) != 0L;
    }

    public boolean testBitZero() {
    }

    public BigInteger toBigInteger() {
    }

    @Override
    public String toString() {
    }
}

