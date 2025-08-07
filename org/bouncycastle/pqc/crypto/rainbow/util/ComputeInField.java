package org.bouncycastle.pqc.crypto.rainbow.util;

public class ComputeInField {
    private short[][] A;
    short[] x;

    public short[][] addSquareMatrix(short[][] arr2_v, short[][] arr2_v1) {
    }

    public short[] addVect(short[] arr_v, short[] arr_v1) {
        if(arr_v.length == arr_v1.length) {
            short[] arr_v2 = new short[arr_v.length];
            for(int v = 0; v < arr_v2.length; ++v) {
                arr_v2[v] = GF2Field.addElem(arr_v[v], arr_v1[v]);
            }
            return arr_v2;
        }
        throw new RuntimeException("Multiplication is not possible!");
    }

    private void computeZerosAbove() throws RuntimeException {
    }

    private void computeZerosUnder(boolean z) throws RuntimeException {
    }

    public short[][] inverse(short[][] arr2_v) {
    }

    public short[][] multMatrix(short v, short[][] arr2_v) {
    }

    public short[] multVect(short v, short[] arr_v) {
        short[] arr_v1 = new short[arr_v.length];
        for(int v1 = 0; v1 < arr_v1.length; ++v1) {
            arr_v1[v1] = GF2Field.multElem(v, arr_v[v1]);
        }
        return arr_v1;
    }

    public short[][] multVects(short[] arr_v, short[] arr_v1) {
    }

    public short[] multiplyMatrix(short[][] arr2_v, short[] arr_v) throws RuntimeException {
    }

    public short[][] multiplyMatrix(short[][] arr2_v, short[][] arr2_v1) throws RuntimeException {
    }

    public short[] solveEquation(short[][] arr2_v, short[] arr_v) {
    }

    private void substitute() throws RuntimeException {
    }
}

