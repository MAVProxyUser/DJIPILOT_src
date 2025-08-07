package org.bouncycastle.pqc.math.linearalgebra;

import java.math.BigInteger;
import java.util.Random;

public class GF2Polynomial {
    private static final int[] bitMask;
    private int blocks;
    private int len;
    private static final boolean[] parity;
    private static Random rand;
    private static final int[] reverseRightMask;
    private static final short[] squaringTable;
    private int[] value;

    static {
    }

    public GF2Polynomial(int v) {
    }

    public GF2Polynomial(int v, String s) {
    }

    public GF2Polynomial(int v, BigInteger bigInteger0) {
        if(v < 1) {
            v = 1;
        }
        this.blocks = (v - 1 >> 5) + 1;
        this.value = new int[this.blocks];
        this.len = v;
        byte[] arr_b = bigInteger0.toByteArray();
        if(arr_b[0] == 0) {
            byte[] arr_b1 = new byte[arr_b.length - 1];
            System.arraycopy(arr_b, 1, arr_b1, 0, arr_b1.length);
            arr_b = arr_b1;
        }
        int v2 = arr_b.length & 3;
        int v3 = (arr_b.length - 1 >> 2) + 1;
        for(int v4 = 0; v4 < v2; ++v4) {
            this.value[v3 - 1] |= (arr_b[v4] & 0xFF) << (v2 - 1 - v4 << 3);
        }
        for(int v1 = 0; v1 <= arr_b.length - 4 >> 2; ++v1) {
            int v5 = arr_b.length - 1 - (v1 << 2);
            int[] arr_v = this.value;
            arr_v[v1] = arr_b[v5] & 0xFF;
            arr_v[v1] |= arr_b[v5 - 1] << 8 & 0xFF00;
            arr_v[v1] |= arr_b[v5 - 2] << 16 & 0xFF0000;
            arr_v[v1] |= arr_b[v5 - 3] << 24 & 0xFF000000;
        }
        int v6 = this.len;
        if((v6 & 0x1F) != 0) {
            int v7 = this.blocks - 1;
            this.value[v7] &= GF2Polynomial.reverseRightMask[v6 & 0x1F];
        }
        this.reduceN();
    }

    public GF2Polynomial(int v, Random random0) {
    }

    public GF2Polynomial(int v, byte[] arr_b) {
    }

    public GF2Polynomial(int v, int[] arr_v) {
    }

    public GF2Polynomial(GF2Polynomial gF2Polynomial0) {
        this.len = gF2Polynomial0.len;
        this.blocks = gF2Polynomial0.blocks;
        this.value = IntUtils.clone(gF2Polynomial0.value);
    }

    public GF2Polynomial add(GF2Polynomial gF2Polynomial0) {
    }

    public void addToThis(GF2Polynomial gF2Polynomial0) {
    }

    public void assignAll() {
    }

    public void assignOne() {
    }

    public void assignX() {
    }

    public void assignZero() {
    }

    @Override
    public Object clone() {
    }

    public GF2Polynomial[] divide(GF2Polynomial gF2Polynomial0) throws RuntimeException {
        GF2Polynomial[] arr_gF2Polynomial = new GF2Polynomial[2];
        GF2Polynomial gF2Polynomial1 = new GF2Polynomial(this.len);
        GF2Polynomial gF2Polynomial2 = new GF2Polynomial(this);
        GF2Polynomial gF2Polynomial3 = new GF2Polynomial(gF2Polynomial0);
        if(!gF2Polynomial3.isZero()) {
            gF2Polynomial2.reduceN();
            gF2Polynomial3.reduceN();
            int v = gF2Polynomial2.len;
            int v1 = gF2Polynomial3.len;
            if(v < v1) {
                arr_gF2Polynomial[0] = new GF2Polynomial(0);
                arr_gF2Polynomial[1] = gF2Polynomial2;
                return arr_gF2Polynomial;
            }
            int v2 = v - v1;
            gF2Polynomial1.expandN(v2 + 1);
            while(v2 >= 0) {
                gF2Polynomial2.subtractFromThis(gF2Polynomial3.shiftLeft(v2));
                gF2Polynomial2.reduceN();
                gF2Polynomial1.xorBit(v2);
                v2 = gF2Polynomial2.len - gF2Polynomial3.len;
            }
            arr_gF2Polynomial[0] = gF2Polynomial1;
            arr_gF2Polynomial[1] = gF2Polynomial2;
            return arr_gF2Polynomial;
        }
        throw new RuntimeException();
    }

    private void doShiftBlocksLeft(int v) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public void expandN(int v) {
    }

    public GF2Polynomial gcd(GF2Polynomial gF2Polynomial0) throws RuntimeException {
    }

    public int getBit(int v) {
        if(v >= 0) {
            if(v > this.len - 1) {
                return 0;
            }
            return (GF2Polynomial.bitMask[v & 0x1F] & this.value[v >>> 5]) == 0 ? 0 : 1;
        }
        throw new RuntimeException();
    }

    public int getLength() {
    }

    @Override
    public int hashCode() {
    }

    public GF2Polynomial increase() {
    }

    public void increaseThis() {
        this.xorBit(0);
    }

    public boolean isIrreducible() {
    }

    public boolean isOne() {
    }

    public boolean isZero() {
    }

    private GF2Polynomial karaMult(GF2Polynomial gF2Polynomial0) {
        GF2Polynomial gF2Polynomial1 = new GF2Polynomial(this.len << 1);
        int v = this.len;
        if(v <= 0x20) {
            gF2Polynomial1.value = GF2Polynomial.mult32(this.value[0], gF2Polynomial0.value[0]);
            return gF2Polynomial1;
        }
        if(v <= 0x40) {
            gF2Polynomial1.value = GF2Polynomial.mult64(this.value, gF2Polynomial0.value);
            return gF2Polynomial1;
        }
        if(v <= 0x80) {
            gF2Polynomial1.value = GF2Polynomial.mult128(this.value, gF2Polynomial0.value);
            return gF2Polynomial1;
        }
        if(v <= 0x100) {
            gF2Polynomial1.value = GF2Polynomial.mult256(this.value, gF2Polynomial0.value);
            return gF2Polynomial1;
        }
        if(v <= 0x200) {
            gF2Polynomial1.value = GF2Polynomial.mult512(this.value, gF2Polynomial0.value);
            return gF2Polynomial1;
        }
        int v1 = GF2Polynomial.bitMask[IntegerFunctions.floorLog(v - 1)];
        int v2 = (v1 - 1 >> 5) + 1;
        GF2Polynomial gF2Polynomial2 = this.lower(v2);
        GF2Polynomial gF2Polynomial3 = this.upper(v2);
        GF2Polynomial gF2Polynomial4 = gF2Polynomial0.lower(v2);
        GF2Polynomial gF2Polynomial5 = gF2Polynomial0.upper(v2);
        GF2Polynomial gF2Polynomial6 = gF2Polynomial3.karaMult(gF2Polynomial5);
        GF2Polynomial gF2Polynomial7 = gF2Polynomial2.karaMult(gF2Polynomial4);
        gF2Polynomial2.addToThis(gF2Polynomial3);
        gF2Polynomial4.addToThis(gF2Polynomial5);
        GF2Polynomial gF2Polynomial8 = gF2Polynomial2.karaMult(gF2Polynomial4);
        gF2Polynomial1.shiftLeftAddThis(gF2Polynomial6, v1 << 1);
        gF2Polynomial1.shiftLeftAddThis(gF2Polynomial6, v1);
        gF2Polynomial1.shiftLeftAddThis(gF2Polynomial8, v1);
        gF2Polynomial1.shiftLeftAddThis(gF2Polynomial7, v1);
        gF2Polynomial1.addToThis(gF2Polynomial7);
        return gF2Polynomial1;
    }

    private GF2Polynomial lower(int v) {
    }

    private static int[] mult128(int[] arr_v, int[] arr_v1) {
        int[] arr_v2 = new int[8];
        int[] arr_v3 = new int[2];
        System.arraycopy(arr_v, 0, arr_v3, 0, Math.min(2, arr_v.length));
        int[] arr_v4 = new int[2];
        if(arr_v.length > 2) {
            System.arraycopy(arr_v, 2, arr_v4, 0, Math.min(2, arr_v.length - 2));
        }
        int[] arr_v5 = new int[2];
        System.arraycopy(arr_v1, 0, arr_v5, 0, Math.min(2, arr_v1.length));
        int[] arr_v6 = new int[2];
        if(arr_v1.length > 2) {
            System.arraycopy(arr_v1, 2, arr_v6, 0, Math.min(2, arr_v1.length - 2));
        }
        if(arr_v4[1] != 0 || arr_v6[1] != 0) {
            int[] arr_v8 = GF2Polynomial.mult64(arr_v4, arr_v6);
            arr_v2[7] ^= arr_v8[3];
            arr_v2[6] ^= arr_v8[2];
            arr_v2[5] ^= arr_v8[1] ^ arr_v8[3];
            arr_v2[4] ^= arr_v8[0] ^ arr_v8[2];
            arr_v2[3] ^= arr_v8[1];
            arr_v2[2] ^= arr_v8[0];
        }
        else if(arr_v4[0] != 0 || arr_v6[0] != 0) {
            int[] arr_v7 = GF2Polynomial.mult32(arr_v4[0], arr_v6[0]);
            arr_v2[5] ^= arr_v7[1];
            arr_v2[4] ^= arr_v7[0];
            arr_v2[3] ^= arr_v7[1];
            arr_v2[2] ^= arr_v7[0];
        }
        arr_v4[0] ^= arr_v3[0];
        arr_v4[1] ^= arr_v3[1];
        arr_v6[0] ^= arr_v5[0];
        arr_v6[1] ^= arr_v5[1];
        if(arr_v4[1] == 0 && arr_v6[1] == 0) {
            int[] arr_v9 = GF2Polynomial.mult32(arr_v4[0], arr_v6[0]);
            arr_v2[3] ^= arr_v9[1];
            arr_v2[2] ^= arr_v9[0];
        }
        else {
            int[] arr_v10 = GF2Polynomial.mult64(arr_v4, arr_v6);
            arr_v2[5] ^= arr_v10[3];
            arr_v2[4] ^= arr_v10[2];
            arr_v2[3] ^= arr_v10[1];
            arr_v2[2] ^= arr_v10[0];
        }
        if(arr_v3[1] == 0 && arr_v5[1] == 0) {
            int[] arr_v11 = GF2Polynomial.mult32(arr_v3[0], arr_v5[0]);
            arr_v2[3] ^= arr_v11[1];
            arr_v2[2] ^= arr_v11[0];
            arr_v2[1] ^= arr_v11[1];
            arr_v2[0] ^= arr_v11[0];
            return arr_v2;
        }
        int[] arr_v12 = GF2Polynomial.mult64(arr_v3, arr_v5);
        arr_v2[5] ^= arr_v12[3];
        arr_v2[4] ^= arr_v12[2];
        arr_v2[3] ^= arr_v12[1] ^ arr_v12[3];
        arr_v2[2] ^= arr_v12[0] ^ arr_v12[2];
        arr_v2[1] ^= arr_v12[1];
        arr_v2[0] ^= arr_v12[0];
        return arr_v2;
    }

    private static int[] mult256(int[] arr_v, int[] arr_v1) {
    }

    private static int[] mult32(int v, int v1) {
    }

    private static int[] mult512(int[] arr_v, int[] arr_v1) {
        int[] arr_v2 = new int[0x20];
        int[] arr_v3 = new int[8];
        System.arraycopy(arr_v, 0, arr_v3, 0, Math.min(8, arr_v.length));
        int[] arr_v4 = new int[8];
        if(arr_v.length > 8) {
            System.arraycopy(arr_v, 8, arr_v4, 0, Math.min(8, arr_v.length - 8));
        }
        int[] arr_v5 = new int[8];
        System.arraycopy(arr_v1, 0, arr_v5, 0, Math.min(8, arr_v1.length));
        int[] arr_v6 = new int[8];
        if(arr_v1.length > 8) {
            System.arraycopy(arr_v1, 8, arr_v6, 0, Math.min(8, arr_v1.length - 8));
        }
        int[] arr_v7 = GF2Polynomial.mult256(arr_v4, arr_v6);
        arr_v2[0x1F] ^= arr_v7[15];
        arr_v2[30] ^= arr_v7[14];
        arr_v2[29] ^= arr_v7[13];
        arr_v2[28] ^= arr_v7[12];
        arr_v2[27] ^= arr_v7[11];
        arr_v2[26] ^= arr_v7[10];
        arr_v2[25] ^= arr_v7[9];
        arr_v2[24] ^= arr_v7[8];
        arr_v2[23] ^= arr_v7[7] ^ arr_v7[15];
        arr_v2[22] ^= arr_v7[6] ^ arr_v7[14];
        arr_v2[21] ^= arr_v7[5] ^ arr_v7[13];
        arr_v2[20] ^= arr_v7[4] ^ arr_v7[12];
        arr_v2[19] ^= arr_v7[3] ^ arr_v7[11];
        arr_v2[18] ^= arr_v7[2] ^ arr_v7[10];
        arr_v2[17] ^= arr_v7[1] ^ arr_v7[9];
        arr_v2[16] ^= arr_v7[0] ^ arr_v7[8];
        arr_v2[15] ^= arr_v7[7];
        arr_v2[14] ^= arr_v7[6];
        arr_v2[13] ^= arr_v7[5];
        arr_v2[12] ^= arr_v7[4];
        arr_v2[11] ^= arr_v7[3];
        arr_v2[10] ^= arr_v7[2];
        arr_v2[9] ^= arr_v7[1];
        arr_v2[8] ^= arr_v7[0];
        arr_v4[0] ^= arr_v3[0];
        arr_v4[1] ^= arr_v3[1];
        arr_v4[2] ^= arr_v3[2];
        arr_v4[3] ^= arr_v3[3];
        arr_v4[4] ^= arr_v3[4];
        arr_v4[5] ^= arr_v3[5];
        arr_v4[6] ^= arr_v3[6];
        arr_v4[7] ^= arr_v3[7];
        arr_v6[0] ^= arr_v5[0];
        arr_v6[1] ^= arr_v5[1];
        arr_v6[2] ^= arr_v5[2];
        arr_v6[3] ^= arr_v5[3];
        arr_v6[4] ^= arr_v5[4];
        arr_v6[5] ^= arr_v5[5];
        arr_v6[6] ^= arr_v5[6];
        arr_v6[7] ^= arr_v5[7];
        int[] arr_v8 = GF2Polynomial.mult256(arr_v4, arr_v6);
        arr_v2[23] ^= arr_v8[15];
        arr_v2[22] ^= arr_v8[14];
        arr_v2[21] ^= arr_v8[13];
        arr_v2[20] ^= arr_v8[12];
        arr_v2[19] ^= arr_v8[11];
        arr_v2[18] ^= arr_v8[10];
        arr_v2[17] ^= arr_v8[9];
        arr_v2[16] ^= arr_v8[8];
        arr_v2[15] ^= arr_v8[7];
        arr_v2[14] ^= arr_v8[6];
        arr_v2[13] ^= arr_v8[5];
        arr_v2[12] ^= arr_v8[4];
        arr_v2[11] ^= arr_v8[3];
        arr_v2[10] ^= arr_v8[2];
        arr_v2[9] ^= arr_v8[1];
        arr_v2[8] ^= arr_v8[0];
        int[] arr_v9 = GF2Polynomial.mult256(arr_v3, arr_v5);
        arr_v2[23] ^= arr_v9[15];
        arr_v2[22] ^= arr_v9[14];
        arr_v2[21] ^= arr_v9[13];
        arr_v2[20] ^= arr_v9[12];
        arr_v2[19] ^= arr_v9[11];
        arr_v2[18] ^= arr_v9[10];
        arr_v2[17] ^= arr_v9[9];
        arr_v2[16] ^= arr_v9[8];
        arr_v2[15] ^= arr_v9[7] ^ arr_v9[15];
        arr_v2[14] ^= arr_v9[6] ^ arr_v9[14];
        arr_v2[13] ^= arr_v9[5] ^ arr_v9[13];
        arr_v2[12] ^= arr_v9[4] ^ arr_v9[12];
        arr_v2[11] ^= arr_v9[3] ^ arr_v9[11];
        arr_v2[10] ^= arr_v9[2] ^ arr_v9[10];
        arr_v2[9] ^= arr_v9[1] ^ arr_v9[9];
        arr_v2[8] ^= arr_v9[0] ^ arr_v9[8];
        arr_v2[7] ^= arr_v9[7];
        arr_v2[6] ^= arr_v9[6];
        arr_v2[5] ^= arr_v9[5];
        arr_v2[4] ^= arr_v9[4];
        arr_v2[3] ^= arr_v9[3];
        arr_v2[2] ^= arr_v9[2];
        arr_v2[1] ^= arr_v9[1];
        arr_v2[0] ^= arr_v9[0];
        return arr_v2;
    }

    private static int[] mult64(int[] arr_v, int[] arr_v1) {
    }

    public GF2Polynomial multiply(GF2Polynomial gF2Polynomial0) {
        int v = Math.max(this.len, gF2Polynomial0.len);
        this.expandN(v);
        gF2Polynomial0.expandN(v);
        return this.karaMult(gF2Polynomial0);
    }

    public GF2Polynomial multiplyClassic(GF2Polynomial gF2Polynomial0) {
    }

    public GF2Polynomial quotient(GF2Polynomial gF2Polynomial0) throws RuntimeException {
    }

    public void randomize() {
    }

    public void randomize(Random random0) {
    }

    public void reduceN() {
    }

    void reducePentanomial(int v, int[] arr_v) {
    }

    void reduceTrinomial(int v, int v1) {
    }

    public GF2Polynomial remainder(GF2Polynomial gF2Polynomial0) throws RuntimeException {
        GF2Polynomial gF2Polynomial1 = new GF2Polynomial(this);
        GF2Polynomial gF2Polynomial2 = new GF2Polynomial(gF2Polynomial0);
        if(!gF2Polynomial2.isZero()) {
            gF2Polynomial1.reduceN();
            gF2Polynomial2.reduceN();
            int v = gF2Polynomial1.len;
            int v1 = gF2Polynomial2.len;
            if(v < v1) {
                return gF2Polynomial1;
            }
            while(true) {
                int v2 = v - v1;
                if(v2 < 0) {
                    return gF2Polynomial1;
                }
                gF2Polynomial1.subtractFromThis(gF2Polynomial2.shiftLeft(v2));
                gF2Polynomial1.reduceN();
                v = gF2Polynomial1.len;
                v1 = gF2Polynomial2.len;
            }
            return gF2Polynomial1;
        }
        throw new RuntimeException();
    }

    public void resetBit(int v) throws RuntimeException {
        if(v >= 0) {
            if(v > this.len - 1) {
                return;
            }
            this.value[v >>> 5] &= ~GF2Polynomial.bitMask[v & 0x1F];
            return;
        }
        throw new RuntimeException();
    }

    public void setBit(int v) throws RuntimeException {
    }

    void shiftBlocksLeft() {
        ++this.blocks;
        this.len += 0x20;
        int v = this.blocks;
        int[] arr_v = this.value;
        if(v <= arr_v.length) {
            for(int v1 = v - 1; v1 >= 1; --v1) {
                this.value[v1] = this.value[v1 - 1];
            }
            this.value[0] = 0;
            return;
        }
        int[] arr_v1 = new int[v];
        System.arraycopy(arr_v, 0, arr_v1, 1, v - 1);
        this.value = null;
        this.value = arr_v1;
    }

    public GF2Polynomial shiftLeft() {
    }

    public GF2Polynomial shiftLeft(int v) {
    }

    public void shiftLeftAddThis(GF2Polynomial gF2Polynomial0, int v) {
    }

    public void shiftLeftThis() {
    }

    public GF2Polynomial shiftRight() {
    }

    public void shiftRightThis() {
    }

    public void squareThisBitwise() {
    }

    public void squareThisPreCalc() {
    }

    public GF2Polynomial subtract(GF2Polynomial gF2Polynomial0) {
    }

    public void subtractFromThis(GF2Polynomial gF2Polynomial0) {
    }

    public boolean testBit(int v) {
    }

    public byte[] toByteArray() {
    }

    public BigInteger toFlexiBigInt() {
    }

    public int[] toIntegerArray() {
    }

    public String toString(int v) {
    }

    private GF2Polynomial upper(int v) {
    }

    public boolean vectorMult(GF2Polynomial gF2Polynomial0) throws RuntimeException {
        if(this.len == gF2Polynomial0.len) {
            int v1 = 0;
            for(int v = 0; v < this.blocks; ++v) {
                int v2 = this.value[v] & gF2Polynomial0.value[v];
                v1 = v1 ^ GF2Polynomial.parity[v2 & 0xFF] ^ GF2Polynomial.parity[v2 >>> 8 & 0xFF] ^ GF2Polynomial.parity[v2 >>> 16 & 0xFF] ^ GF2Polynomial.parity[v2 >>> 24 & 0xFF];
            }
            return v1 != 0;
        }
        throw new RuntimeException();
    }

    public GF2Polynomial xor(GF2Polynomial gF2Polynomial0) {
    }

    public void xorBit(int v) throws RuntimeException {
    }

    public void xorThisBy(GF2Polynomial gF2Polynomial0) {
    }

    private void zeroUnusedBits() {
    }
}

