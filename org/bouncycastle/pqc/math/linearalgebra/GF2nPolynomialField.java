package org.bouncycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;
import java.util.Vector;

public class GF2nPolynomialField extends GF2nField {
    private boolean isPentanomial;
    private boolean isTrinomial;
    private int[] pc;
    GF2Polynomial[] squaringMatrix;
    private int tc;

    public GF2nPolynomialField(int v, SecureRandom secureRandom0) {
    }

    public GF2nPolynomialField(int v, SecureRandom secureRandom0, GF2Polynomial gF2Polynomial0) throws RuntimeException {
    }

    public GF2nPolynomialField(int v, SecureRandom secureRandom0, boolean z) {
        super(secureRandom0);
        this.isTrinomial = false;
        this.isPentanomial = false;
        this.pc = new int[3];
        if(v >= 3) {
            this.mDegree = v;
            if(z) {
                this.computeFieldPolynomial();
            }
            else {
                this.computeFieldPolynomial2();
            }
            this.computeSquaringMatrix();
            this.fields = new Vector();
            this.matrices = new Vector();
            return;
        }
        throw new IllegalArgumentException("k must be at least 3");
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nField
    protected void computeCOBMatrix(GF2nField gF2nField0) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nField
    protected void computeFieldPolynomial() {
    }

    protected void computeFieldPolynomial2() {
        if(this.testTrinomials()) {
            return;
        }
        if(this.testPentanomials()) {
            return;
        }
        this.testRandom();
    }

    private void computeSquaringMatrix() {
        GF2Polynomial[] arr_gF2Polynomial = new GF2Polynomial[this.mDegree - 1];
        this.squaringMatrix = new GF2Polynomial[this.mDegree];
        for(int v1 = 0; true; ++v1) {
            GF2Polynomial[] arr_gF2Polynomial1 = this.squaringMatrix;
            if(v1 >= arr_gF2Polynomial1.length) {
                break;
            }
            arr_gF2Polynomial1[v1] = new GF2Polynomial(this.mDegree, "ZERO");
        }
        for(int v = 0; v < this.mDegree - 1; ++v) {
            arr_gF2Polynomial[v] = new GF2Polynomial(1, "ONE").shiftLeft(this.mDegree + v).remainder(this.fieldPolynomial);
        }
        for(int v2 = 1; v2 <= Math.abs(this.mDegree >> 1); ++v2) {
            for(int v3 = 1; v3 <= this.mDegree; ++v3) {
                if(arr_gF2Polynomial[this.mDegree - (v2 << 1)].testBit(this.mDegree - v3)) {
                    this.squaringMatrix[v3 - 1].setBit(this.mDegree - v2);
                }
            }
        }
        for(int v4 = Math.abs(this.mDegree >> 1) + 1; v4 <= this.mDegree; ++v4) {
            this.squaringMatrix[(v4 << 1) - this.mDegree - 1].setBit(this.mDegree - v4);
        }
    }

    public int[] getPc() throws RuntimeException {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.GF2nField
    protected GF2nElement getRandomRoot(GF2Polynomial gF2Polynomial0) {
    }

    public GF2Polynomial getSquaringVector(int v) {
    }

    public int getTc() throws RuntimeException {
    }

    public boolean isPentanomial() {
        return this.isPentanomial;
    }

    public boolean isTrinomial() {
    }

    private boolean testPentanomials() {
    }

    private boolean testRandom() {
        this.fieldPolynomial = new GF2Polynomial(this.mDegree + 1);
        do {
            this.fieldPolynomial.randomize();
            this.fieldPolynomial.setBit(this.mDegree);
            this.fieldPolynomial.setBit(0);
        }
        while(!this.fieldPolynomial.isIrreducible());
        return true;
    }

    private boolean testTrinomials() {
        this.fieldPolynomial = new GF2Polynomial(this.mDegree + 1);
        boolean z = false;
        this.fieldPolynomial.setBit(0);
        this.fieldPolynomial.setBit(this.mDegree);
        for(int v = 1; v < this.mDegree && !z; ++v) {
            this.fieldPolynomial.setBit(v);
            boolean z1 = this.fieldPolynomial.isIrreducible();
            if(z1) {
                this.isTrinomial = true;
                this.tc = v;
                return z1;
            }
            this.fieldPolynomial.resetBit(v);
            z = this.fieldPolynomial.isIrreducible();
        }
        return z;
    }
}

