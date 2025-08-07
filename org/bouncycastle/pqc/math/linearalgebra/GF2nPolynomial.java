package org.bouncycastle.pqc.math.linearalgebra;

public class GF2nPolynomial {
    private GF2nElement[] coeff;
    private int size;

    private GF2nPolynomial(int v) {
    }

    public GF2nPolynomial(int v, GF2nElement gF2nElement0) {
        this.size = v;
        this.coeff = new GF2nElement[this.size];
        for(int v1 = 0; v1 < this.size; ++v1) {
            GF2nElement[] arr_gF2nElement = this.coeff;
            arr_gF2nElement[v1] = (GF2nElement)gF2nElement0.clone();
        }
    }

    public GF2nPolynomial(GF2Polynomial gF2Polynomial0, GF2nField gF2nField0) {
    }

    public GF2nPolynomial(GF2nPolynomial gF2nPolynomial0) {
    }

    public final GF2nPolynomial add(GF2nPolynomial gF2nPolynomial0) throws RuntimeException {
        GF2nPolynomial gF2nPolynomial1;
        int v = 0;
        if(this.size() >= gF2nPolynomial0.size()) {
            gF2nPolynomial1 = new GF2nPolynomial(this.size());
            while(v < gF2nPolynomial0.size()) {
                GF2nElement[] arr_gF2nElement = gF2nPolynomial1.coeff;
                arr_gF2nElement[v] = (GF2nElement)this.coeff[v].add(gF2nPolynomial0.coeff[v]);
                ++v;
            }
            while(v < this.size()) {
                gF2nPolynomial1.coeff[v] = this.coeff[v];
                ++v;
            }
        }
        else {
            gF2nPolynomial1 = new GF2nPolynomial(gF2nPolynomial0.size());
            while(v < this.size()) {
                GF2nElement[] arr_gF2nElement1 = gF2nPolynomial1.coeff;
                arr_gF2nElement1[v] = (GF2nElement)this.coeff[v].add(gF2nPolynomial0.coeff[v]);
                ++v;
            }
            while(v < gF2nPolynomial0.size()) {
                gF2nPolynomial1.coeff[v] = gF2nPolynomial0.coeff[v];
                ++v;
            }
        }
        return gF2nPolynomial1;
    }

    public final void assignZeroToElements() {
    }

    public final GF2nElement at(int v) {
    }

    public final GF2nPolynomial[] divide(GF2nPolynomial gF2nPolynomial0) throws RuntimeException, ArithmeticException {
    }

    public final void enlarge(int v) {
    }

    @Override
    public final boolean equals(Object object0) {
    }

    public final GF2nPolynomial gcd(GF2nPolynomial gF2nPolynomial0) throws RuntimeException, ArithmeticException {
    }

    public final int getDegree() {
        for(int v = this.size - 1; v >= 0; --v) {
            if(!this.coeff[v].isZero()) {
                return v;
            }
        }
        return -1;
    }

    @Override
    public int hashCode() {
    }

    public final boolean isZero() {
    }

    public final GF2nPolynomial multiply(GF2nPolynomial gF2nPolynomial0) throws RuntimeException {
    }

    public final GF2nPolynomial multiplyAndReduce(GF2nPolynomial gF2nPolynomial0, GF2nPolynomial gF2nPolynomial1) throws RuntimeException, ArithmeticException {
    }

    public final GF2nPolynomial quotient(GF2nPolynomial gF2nPolynomial0) throws RuntimeException, ArithmeticException {
    }

    public final GF2nPolynomial reduce(GF2nPolynomial gF2nPolynomial0) throws RuntimeException, ArithmeticException {
        return this.remainder(gF2nPolynomial0);
    }

    public final GF2nPolynomial remainder(GF2nPolynomial gF2nPolynomial0) throws RuntimeException, ArithmeticException {
    }

    public final GF2nPolynomial scalarMultiply(GF2nElement gF2nElement0) throws RuntimeException {
    }

    public final void set(int v, GF2nElement gF2nElement0) {
    }

    public final GF2nPolynomial shiftLeft(int v) {
        if(v <= 0) {
            return new GF2nPolynomial(this);
        }
        GF2nPolynomial gF2nPolynomial0 = new GF2nPolynomial(this.size + v, this.coeff[0]);
        gF2nPolynomial0.assignZeroToElements();
        for(int v1 = 0; v1 < this.size; ++v1) {
            gF2nPolynomial0.coeff[v1 + v] = this.coeff[v1];
        }
        return gF2nPolynomial0;
    }

    public final void shiftThisLeft(int v) {
    }

    public final void shrink() {
        int v;
        for(v = this.size - 1; (this.coeff[v].isZero()) && v > 0; --v) {
        }
        if(v + 1 < this.size) {
            GF2nElement[] arr_gF2nElement = new GF2nElement[v + 1];
            System.arraycopy(this.coeff, 0, arr_gF2nElement, 0, v + 1);
            this.coeff = arr_gF2nElement;
            this.size = v + 1;
        }
    }

    public final int size() {
    }
}

