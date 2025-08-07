package org.bouncycastle.pqc.math.linearalgebra;

import java.math.BigInteger;
import java.security.SecureRandom;

public class GF2nONBElement extends GF2nElement {
    private static final int MAXLONG;
    private int mBit;
    private static final long[] mBitmask;
    private static final int[] mIBY64;
    private int mLength;
    private static final long[] mMaxmask;
    private long[] mPol;

    static {
    }

    public GF2nONBElement(GF2nONBElement gF2nONBElement0) {
    }

    public GF2nONBElement(GF2nONBField gF2nONBField0, BigInteger bigInteger0) {
    }

    public GF2nONBElement(GF2nONBField gF2nONBField0, SecureRandom secureRandom0) {
        this.mField = gF2nONBField0;
        this.mDegree = this.mField.getDegree();
        this.mLength = gF2nONBField0.getONBLength();
        this.mBit = gF2nONBField0.getONBBit();
        int v = this.mLength;
        this.mPol = new long[v];
        if(v > 1) {
            for(int v1 = 0; v1 < this.mLength - 1; ++v1) {
                long[] arr_v = this.mPol;
                arr_v[v1] = secureRandom0.nextLong();
            }
            this.mPol[this.mLength - 1] = secureRandom0.nextLong() >>> 0x40 - this.mBit;
            return;
        }
        long[] arr_v1 = this.mPol;
        arr_v1[0] = secureRandom0.nextLong();
        this.mPol[0] >>>= 0x40 - this.mBit;
    }

    public GF2nONBElement(GF2nONBField gF2nONBField0, byte[] arr_b) {
    }

    private GF2nONBElement(GF2nONBField gF2nONBField0, long[] arr_v) {
    }

    public static GF2nONBElement ONE(GF2nONBField gF2nONBField0) {
    }

    public static GF2nONBElement ZERO(GF2nONBField gF2nONBField0) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public GFElement add(GFElement gFElement0) throws RuntimeException {
        GFElement gFElement1 = new GF2nONBElement(this);
        ((GF2nONBElement)gFElement1).addToThis(gFElement0);
        return gFElement1;
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public void addToThis(GFElement gFElement0) throws RuntimeException {
    }

    private void assign(BigInteger bigInteger0) {
    }

    private void assign(byte[] arr_b) {
    }

    private void assign(long[] arr_v) {
        System.arraycopy(arr_v, 0, this.mPol, 0, this.mLength);
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    void assignOne() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    void assignZero() {
        this.mPol = new long[this.mLength];
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public Object clone() {
        return new GF2nONBElement(this);
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public boolean equals(Object object0) {
        if(object0 != null && ((object0 instanceof GF2nONBElement))) {
            for(int v = 0; v < this.mLength; ++v) {
                if(this.mPol[v] != ((GF2nONBElement)object0).mPol[v]) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    private long[] getElement() {
    }

    private long[] getElementReverseOrder() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public int hashCode() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public GF2nElement increase() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public void increaseThis() {
        this.addToThis(GF2nONBElement.ONE(((GF2nONBField)this.mField)));
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public GFElement invert() throws ArithmeticException {
    }

    public void invertThis() throws ArithmeticException {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public boolean isOne() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public boolean isZero() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public GFElement multiply(GFElement gFElement0) throws RuntimeException {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public void multiplyThisBy(GFElement gFElement0) throws RuntimeException {
    }

    void reverseOrder() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public GF2nElement solveQuadraticEquation() throws RuntimeException {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public GF2nElement square() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public GF2nElement squareRoot() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public void squareRootThis() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public void squareThis() {
        long[] arr_v = this.getElement();
        int v = this.mLength - 1;
        int v1 = this.mBit - 1;
        long v2 = GF2nONBElement.mBitmask[0x3F];
        int v3 = 0;
        int v4 = (arr_v[v] & GF2nONBElement.mBitmask[v1]) == 0L ? 0 : 1;
        int v5 = 0;
        while(v5 < v) {
            int v6 = (arr_v[v5] & v2) == 0L ? 0 : 1;
            arr_v[v5] <<= 1;
            if(v4 != 0) {
                arr_v[v5] ^= 1L;
            }
            ++v5;
            v4 = v6;
        }
        if((arr_v[v] & GF2nONBElement.mBitmask[v1]) != 0L) {
            v3 = 1;
        }
        arr_v[v] <<= 1;
        if(v4 != 0) {
            arr_v[v] ^= 1L;
        }
        if(v3 != 0) {
            arr_v[v] ^= GF2nONBElement.mBitmask[v1 + 1];
        }
        this.assign(arr_v);
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    boolean testBit(int v) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public boolean testRightmostBit() {
        return (this.mPol[this.mLength - 1] & GF2nONBElement.mBitmask[this.mBit - 1]) != 0L;
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public byte[] toByteArray() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public BigInteger toFlexiBigInt() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public String toString() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public String toString(int v) {
        StringBuilder stringBuilder0;
        long[] arr_v = this.getElement();
        int v1 = this.mBit;
        String s = "";
        if(v == 2) {
            for(int v2 = v1 - 1; v2 >= 0; --v2) {
                s = (arr_v[arr_v.length - 1] & 1L << v2) == 0L ? s + "0" : s + "1";
            }
            for(int v3 = arr_v.length - 2; v3 >= 0; --v3) {
                for(int v4 = 0x3F; v4 >= 0; --v4) {
                    if(Long.compare(arr_v[v3] & GF2nONBElement.mBitmask[v4], 0L) == 0) {
                        stringBuilder0 = new StringBuilder();
                        stringBuilder0.append(s);
                        stringBuilder0.append("0");
                    }
                    else {
                        stringBuilder0 = new StringBuilder();
                        stringBuilder0.append(s);
                        stringBuilder0.append("1");
                    }
                    s = stringBuilder0.toString();
                }
            }
        }
        else if(v == 16) {
            char[] arr_c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
            for(int v5 = arr_v.length - 1; v5 >= 0; --v5) {
                s = s + arr_c[((int)(arr_v[v5] >>> 60)) & 15] + arr_c[((int)(arr_v[v5] >>> 56)) & 15] + arr_c[((int)(arr_v[v5] >>> 52)) & 15] + arr_c[((int)(arr_v[v5] >>> 0x30)) & 15] + arr_c[((int)(arr_v[v5] >>> 44)) & 15] + arr_c[((int)(arr_v[v5] >>> 40)) & 15] + arr_c[((int)(arr_v[v5] >>> 36)) & 15] + arr_c[((int)(arr_v[v5] >>> 0x20)) & 15] + arr_c[((int)(arr_v[v5] >>> 28)) & 15] + arr_c[((int)(arr_v[v5] >>> 24)) & 15] + arr_c[((int)(arr_v[v5] >>> 20)) & 15] + arr_c[((int)(arr_v[v5] >>> 16)) & 15] + arr_c[((int)(arr_v[v5] >>> 12)) & 15] + arr_c[((int)(arr_v[v5] >>> 8)) & 15] + arr_c[((int)(arr_v[v5] >>> 4)) & 15] + arr_c[((int)arr_v[v5]) & 15] + " ";
            }
        }
        return s;
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public int trace() {
    }
}

