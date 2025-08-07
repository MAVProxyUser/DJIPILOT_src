package org.bouncycastle.pqc.math.linearalgebra;

public class PolynomialRingGF2m {
    private GF2mField field;
    private PolynomialGF2mSmallM p;
    protected PolynomialGF2mSmallM[] sqMatrix;
    protected PolynomialGF2mSmallM[] sqRootMatrix;

    public PolynomialRingGF2m(GF2mField gF2mField0, PolynomialGF2mSmallM polynomialGF2mSmallM0) {
        this.field = gF2mField0;
        this.p = polynomialGF2mSmallM0;
        this.computeSquaringMatrix();
        this.computeSquareRootMatrix();
    }

    private void computeSquareRootMatrix() {
    }

    private void computeSquaringMatrix() {
        int v2;
        int v = this.p.getDegree();
        this.sqMatrix = new PolynomialGF2mSmallM[v];
        for(int v1 = 0; true; ++v1) {
            v2 = v >> 1;
            if(v1 >= v2) {
                break;
            }
            int[] arr_v = new int[(v1 << 1) + 1];
            arr_v[v1 << 1] = 1;
            PolynomialGF2mSmallM[] arr_polynomialGF2mSmallM = this.sqMatrix;
            arr_polynomialGF2mSmallM[v1] = new PolynomialGF2mSmallM(this.field, arr_v);
        }
        while(v2 < v) {
            int[] arr_v1 = new int[(v2 << 1) + 1];
            arr_v1[v2 << 1] = 1;
            PolynomialGF2mSmallM polynomialGF2mSmallM0 = new PolynomialGF2mSmallM(this.field, arr_v1);
            PolynomialGF2mSmallM[] arr_polynomialGF2mSmallM1 = this.sqMatrix;
            arr_polynomialGF2mSmallM1[v2] = polynomialGF2mSmallM0.mod(this.p);
            ++v2;
        }
    }

    public PolynomialGF2mSmallM[] getSquareRootMatrix() {
        return this.sqRootMatrix;
    }

    public PolynomialGF2mSmallM[] getSquaringMatrix() {
    }

    private static void swapColumns(PolynomialGF2mSmallM[] arr_polynomialGF2mSmallM, int v, int v1) {
        PolynomialGF2mSmallM polynomialGF2mSmallM0 = arr_polynomialGF2mSmallM[v];
        arr_polynomialGF2mSmallM[v] = arr_polynomialGF2mSmallM[v1];
        arr_polynomialGF2mSmallM[v1] = polynomialGF2mSmallM0;
    }
}

