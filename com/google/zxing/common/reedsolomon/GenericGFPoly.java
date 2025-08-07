package com.google.zxing.common.reedsolomon;

final class GenericGFPoly {
    private final int[] coefficients;
    private final GenericGF field;

    GenericGFPoly(GenericGF genericGF0, int[] arr_v) {
        if(arr_v.length != 0) {
            this.field = genericGF0;
            if(arr_v.length > 1 && arr_v[0] == 0) {
                int v;
                for(v = 1; v < arr_v.length && arr_v[v] == 0; ++v) {
                }
                if(v == arr_v.length) {
                    this.coefficients = new int[]{0};
                    return;
                }
                this.coefficients = new int[arr_v.length - v];
                System.arraycopy(arr_v, v, this.coefficients, 0, this.coefficients.length);
                return;
            }
            this.coefficients = arr_v;
            return;
        }
        throw new IllegalArgumentException();
    }

    GenericGFPoly addOrSubtract(GenericGFPoly genericGFPoly0) {
    }

    GenericGFPoly[] divide(GenericGFPoly genericGFPoly0) {
    }

    int evaluateAt(int v) {
    }

    int getCoefficient(int v) {
    }

    int[] getCoefficients() {
    }

    int getDegree() {
        return this.coefficients.length - 1;
    }

    boolean isZero() {
        return this.coefficients[0] == 0;
    }

    GenericGFPoly multiply(int v) {
    }

    GenericGFPoly multiply(GenericGFPoly genericGFPoly0) {
    }

    GenericGFPoly multiplyByMonomial(int v, int v1) {
        if(v >= 0) {
            if(v1 == 0) {
                return this.field.getZero();
            }
            int[] arr_v = new int[v + this.coefficients.length];
            for(int v2 = 0; v2 < this.coefficients.length; ++v2) {
                arr_v[v2] = this.field.multiply(this.coefficients[v2], v1);
            }
            return new GenericGFPoly(this.field, arr_v);
        }
        throw new IllegalArgumentException();
    }

    @Override
    public String toString() {
    }
}

