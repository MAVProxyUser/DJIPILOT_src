package org.bouncycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;

public class PolynomialGF2mSmallM {
    public static final char RANDOM_IRREDUCIBLE_POLYNOMIAL;
    private int[] coefficients;
    private int degree;
    private GF2mField field;

    public PolynomialGF2mSmallM(GF2mField gF2mField0) {
        this.field = gF2mField0;
        this.degree = -1;
        this.coefficients = new int[1];
    }

    public PolynomialGF2mSmallM(GF2mField gF2mField0, int v) {
        this.field = gF2mField0;
        this.degree = v;
        this.coefficients = new int[v + 1];
        this.coefficients[v] = 1;
    }

    public PolynomialGF2mSmallM(GF2mField gF2mField0, int v, char c, SecureRandom secureRandom0) {
        this.field = gF2mField0;
        if(c == 73) {
            this.coefficients = this.createRandomIrreduciblePolynomial(v, secureRandom0);
            this.computeDegree();
            return;
        }
        throw new IllegalArgumentException(" Error: type " + c + " is not defined for GF2smallmPolynomial");
    }

    public PolynomialGF2mSmallM(GF2mField gF2mField0, byte[] arr_b) {
    }

    public PolynomialGF2mSmallM(GF2mField gF2mField0, int[] arr_v) {
    }

    public PolynomialGF2mSmallM(GF2mVector gF2mVector0) {
    }

    public PolynomialGF2mSmallM(PolynomialGF2mSmallM polynomialGF2mSmallM0) {
    }

    private int[] add(int[] arr_v, int[] arr_v1) {
    }

    public PolynomialGF2mSmallM add(PolynomialGF2mSmallM polynomialGF2mSmallM0) {
    }

    public PolynomialGF2mSmallM addMonomial(int v) {
        int[] arr_v = new int[v + 1];
        arr_v[v] = 1;
        int[] arr_v1 = this.add(this.coefficients, arr_v);
        return new PolynomialGF2mSmallM(this.field, arr_v1);
    }

    public void addToThis(PolynomialGF2mSmallM polynomialGF2mSmallM0) {
    }

    private static int computeDegree(int[] arr_v) {
    }

    private void computeDegree() {
    }

    private int[] createRandomIrreduciblePolynomial(int v, SecureRandom secureRandom0) {
    }

    private int[][] div(int[] arr_v, int[] arr_v1) {
    }

    public PolynomialGF2mSmallM[] div(PolynomialGF2mSmallM polynomialGF2mSmallM0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int evaluateAt(int v) {
    }

    private int[] gcd(int[] arr_v, int[] arr_v1) {
    }

    public PolynomialGF2mSmallM gcd(PolynomialGF2mSmallM polynomialGF2mSmallM0) {
    }

    public int getCoefficient(int v) {
    }

    public int getDegree() {
    }

    public byte[] getEncoded() {
    }

    public int getHeadCoefficient() {
    }

    @Override
    public int hashCode() {
    }

    private static int headCoefficient(int[] arr_v) {
    }

    private static boolean isEqual(int[] arr_v, int[] arr_v1) {
    }

    private boolean isIrreducible(int[] arr_v) {
    }

    private int[] mod(int[] arr_v, int[] arr_v1) {
        int v = PolynomialGF2mSmallM.computeDegree(arr_v1);
        if(v != -1) {
            int[] arr_v2 = new int[arr_v.length];
            int v1 = this.field.inverse(PolynomialGF2mSmallM.headCoefficient(arr_v1));
            System.arraycopy(arr_v, 0, arr_v2, 0, arr_v2.length);
            while(v <= PolynomialGF2mSmallM.computeDegree(arr_v2)) {
                int v2 = PolynomialGF2mSmallM.headCoefficient(arr_v2);
                int v3 = this.field.mult(v2, v1);
                arr_v2 = this.add(this.multWithElement(PolynomialGF2mSmallM.multWithMonomial(arr_v1, PolynomialGF2mSmallM.computeDegree(arr_v2) - v), v3), arr_v2);
            }
            return arr_v2;
        }
        throw new ArithmeticException("Division by zero");
    }

    public PolynomialGF2mSmallM mod(PolynomialGF2mSmallM polynomialGF2mSmallM0) {
        int[] arr_v = this.mod(this.coefficients, polynomialGF2mSmallM0.coefficients);
        return new PolynomialGF2mSmallM(this.field, arr_v);
    }

    private int[] modDiv(int[] arr_v, int[] arr_v1, int[] arr_v2) {
        int[] arr_v3 = PolynomialGF2mSmallM.normalForm(arr_v2);
        int[] arr_v4 = this.mod(arr_v1, arr_v2);
        int[] arr_v5 = {0};
        int[] arr_v6 = this.mod(arr_v, arr_v2);
        while(PolynomialGF2mSmallM.computeDegree(arr_v4) != -1) {
            int[][] arr2_v = this.div(arr_v3, arr_v4);
            int[] arr_v7 = PolynomialGF2mSmallM.normalForm(arr_v4);
            int[] arr_v8 = PolynomialGF2mSmallM.normalForm(arr2_v[1]);
            int[] arr_v9 = this.add(arr_v5, this.modMultiply(arr2_v[0], arr_v6, arr_v2));
            arr_v5 = PolynomialGF2mSmallM.normalForm(arr_v6);
            arr_v6 = PolynomialGF2mSmallM.normalForm(arr_v9);
            arr_v3 = arr_v7;
            arr_v4 = arr_v8;
        }
        return this.multWithElement(arr_v5, this.field.inverse(PolynomialGF2mSmallM.headCoefficient(arr_v3)));
    }

    public PolynomialGF2mSmallM modDiv(PolynomialGF2mSmallM polynomialGF2mSmallM0, PolynomialGF2mSmallM polynomialGF2mSmallM1) {
    }

    public PolynomialGF2mSmallM modInverse(PolynomialGF2mSmallM polynomialGF2mSmallM0) {
    }

    private int[] modMultiply(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public PolynomialGF2mSmallM modMultiply(PolynomialGF2mSmallM polynomialGF2mSmallM0, PolynomialGF2mSmallM polynomialGF2mSmallM1) {
    }

    public PolynomialGF2mSmallM[] modPolynomialToFracton(PolynomialGF2mSmallM polynomialGF2mSmallM0) {
    }

    public PolynomialGF2mSmallM modSquareMatrix(PolynomialGF2mSmallM[] arr_polynomialGF2mSmallM) {
    }

    public PolynomialGF2mSmallM modSquareRoot(PolynomialGF2mSmallM polynomialGF2mSmallM0) {
    }

    public PolynomialGF2mSmallM modSquareRootMatrix(PolynomialGF2mSmallM[] arr_polynomialGF2mSmallM) {
    }

    public void multThisWithElement(int v) {
        if(this.field.isElementOfThisField(v)) {
            this.coefficients = this.multWithElement(this.coefficients, v);
            this.computeDegree();
            return;
        }
        throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
    }

    private int[] multWithElement(int[] arr_v, int v) {
    }

    public PolynomialGF2mSmallM multWithElement(int v) {
        if(this.field.isElementOfThisField(v)) {
            int[] arr_v = this.multWithElement(this.coefficients, v);
            return new PolynomialGF2mSmallM(this.field, arr_v);
        }
        throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
    }

    private static int[] multWithMonomial(int[] arr_v, int v) {
    }

    public PolynomialGF2mSmallM multWithMonomial(int v) {
    }

    private int[] multiply(int[] arr_v, int[] arr_v1) {
    }

    public PolynomialGF2mSmallM multiply(PolynomialGF2mSmallM polynomialGF2mSmallM0) {
    }

    private static int[] normalForm(int[] arr_v) {
    }

    @Override
    public String toString() {
    }
}

