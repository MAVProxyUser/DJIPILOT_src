package org.bouncycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;

public class GF2mField {
    private int degree;
    private int polynomial;

    public GF2mField(int v) {
    }

    public GF2mField(int v, int v1) {
    }

    public GF2mField(GF2mField gF2mField0) {
    }

    public GF2mField(byte[] arr_b) {
    }

    public int add(int v, int v1) {
        return v ^ v1;
    }

    public String elementToStr(int v) {
    }

    @Override
    public boolean equals(Object object0) {
        return object0 != null && ((object0 instanceof GF2mField)) && this.degree == ((GF2mField)object0).degree && this.polynomial == ((GF2mField)object0).polynomial;
    }

    public int exp(int v, int v1) {
    }

    public int getDegree() {
        return this.degree;
    }

    public byte[] getEncoded() {
    }

    public int getPolynomial() {
    }

    public int getRandomElement(SecureRandom secureRandom0) {
    }

    public int getRandomNonZeroElement() {
    }

    public int getRandomNonZeroElement(SecureRandom secureRandom0) {
    }

    @Override
    public int hashCode() {
    }

    public int inverse(int v) {
        return this.exp(v, (1 << this.degree) - 2);
    }

    public boolean isElementOfThisField(int v) {
    }

    public int mult(int v, int v1) {
    }

    private static String polyToString(int v) {
    }

    public int sqRoot(int v) {
        for(int v1 = 1; v1 < this.degree; ++v1) {
            v = this.mult(v, v);
        }
        return v;
    }

    @Override
    public String toString() {
    }
}

