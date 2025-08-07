package org.bouncycastle.pqc.math.linearalgebra;

import java.math.BigInteger;
import java.util.Random;

public class GF2nPolynomialElement extends GF2nElement {
    private static final int[] bitMask;
    private GF2Polynomial polynomial;

    static {
    }

    public GF2nPolynomialElement(GF2nPolynomialElement gF2nPolynomialElement0) {
    }

    public GF2nPolynomialElement(GF2nPolynomialField gF2nPolynomialField0, Random random0) {
    }

    public GF2nPolynomialElement(GF2nPolynomialField gF2nPolynomialField0, GF2Polynomial gF2Polynomial0) {
    }

    public GF2nPolynomialElement(GF2nPolynomialField gF2nPolynomialField0, byte[] arr_b) {
    }

    public GF2nPolynomialElement(GF2nPolynomialField gF2nPolynomialField0, int[] arr_v) {
    }

    public static GF2nPolynomialElement ONE(GF2nPolynomialField gF2nPolynomialField0) {
    }

    public static GF2nPolynomialElement ZERO(GF2nPolynomialField gF2nPolynomialField0) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public GFElement add(GFElement gFElement0) throws RuntimeException {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public void addToThis(GFElement gFElement0) throws RuntimeException {
        if((gFElement0 instanceof GF2nPolynomialElement)) {
            if(this.mField.equals(((GF2nPolynomialElement)gFElement0).mField)) {
                this.polynomial.addToThis(((GF2nPolynomialElement)gFElement0).polynomial);
                return;
            }
            throw new RuntimeException();
        }
        throw new RuntimeException();
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    void assignOne() {
        this.polynomial.assignOne();
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    void assignZero() {
        this.polynomial.assignZero();
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public Object clone() {
        return new GF2nPolynomialElement(this);
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public boolean equals(Object object0) {
    }

    private GF2Polynomial getGF2Polynomial() {
    }

    private GF2nPolynomialElement halfTrace() throws RuntimeException {
        if((this.mDegree & 1) != 0) {
            GF2nPolynomialElement gF2nPolynomialElement0 = new GF2nPolynomialElement(this);
            for(int v = 1; v <= this.mDegree - 1 >> 1; ++v) {
                gF2nPolynomialElement0.squareThis();
                gF2nPolynomialElement0.squareThis();
                gF2nPolynomialElement0.addToThis(this);
            }
            return gF2nPolynomialElement0;
        }
        throw new RuntimeException();
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public int hashCode() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public GF2nElement increase() {
        GF2nElement gF2nElement0 = new GF2nPolynomialElement(this);
        ((GF2nPolynomialElement)gF2nElement0).increaseThis();
        return gF2nElement0;
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public void increaseThis() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public GFElement invert() throws ArithmeticException {
    }

    public GF2nPolynomialElement invertEEA() throws ArithmeticException {
    }

    public GF2nPolynomialElement invertMAIA() throws ArithmeticException {
    }

    public GF2nPolynomialElement invertSquare() throws ArithmeticException {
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

    public GF2nPolynomialElement power(int v) {
    }

    private void randomize(Random random0) {
        this.polynomial.expandN(this.mDegree);
        this.polynomial.randomize(random0);
    }

    private void reducePentanomialBitwise(int[] arr_v) {
    }

    private void reduceThis() {
        int[] arr_v;
        int v;
        if(this.polynomial.getLength() > this.mDegree) {
            if(((GF2nPolynomialField)this.mField).isTrinomial()) {
                try {
                    v = ((GF2nPolynomialField)this.mField).getTc();
                }
                catch(RuntimeException unused_ex) {
                    throw new RuntimeException("GF2nPolynomialElement.reduce: the field polynomial is not a trinomial");
                }
                if(this.mDegree - v > 0x20 && this.polynomial.getLength() <= this.mDegree << 1) {
                    this.polynomial.reduceTrinomial(this.mDegree, v);
                    return;
                }
                this.reduceTrinomialBitwise(v);
                return;
            }
            if(((GF2nPolynomialField)this.mField).isPentanomial()) {
                try {
                    arr_v = ((GF2nPolynomialField)this.mField).getPc();
                }
                catch(RuntimeException unused_ex) {
                    throw new RuntimeException("GF2nPolynomialElement.reduce: the field polynomial is not a pentanomial");
                }
                if(this.mDegree - arr_v[2] > 0x20 && this.polynomial.getLength() <= this.mDegree << 1) {
                    this.polynomial.reducePentanomial(this.mDegree, arr_v);
                    return;
                }
                this.reducePentanomialBitwise(arr_v);
                return;
            }
            this.polynomial = this.polynomial.remainder(this.mField.getFieldPolynomial());
            this.polynomial.expandN(this.mDegree);
            return;
        }
        if(this.polynomial.getLength() < this.mDegree) {
            this.polynomial.expandN(this.mDegree);
        }
    }

    private void reduceTrinomialBitwise(int v) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public GF2nElement solveQuadraticEquation() throws RuntimeException {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public GF2nElement square() {
    }

    public GF2nPolynomialElement squareBitwise() {
    }

    public GF2nPolynomialElement squareMatrix() {
    }

    public GF2nPolynomialElement squarePreCalc() {
        GF2nPolynomialElement gF2nPolynomialElement0 = new GF2nPolynomialElement(this);
        gF2nPolynomialElement0.squareThisPreCalc();
        gF2nPolynomialElement0.reduceThis();
        return gF2nPolynomialElement0;
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public GF2nElement squareRoot() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public void squareRootThis() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public void squareThis() {
    }

    public void squareThisBitwise() {
    }

    public void squareThisMatrix() {
    }

    public void squareThisPreCalc() {
        this.polynomial.squareThisPreCalc();
        this.reduceThis();
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    boolean testBit(int v) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public boolean testRightmostBit() {
        return this.polynomial.testBit(0);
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
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public int trace() {
    }
}

