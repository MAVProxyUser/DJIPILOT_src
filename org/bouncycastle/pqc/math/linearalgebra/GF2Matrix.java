package org.bouncycastle.pqc.math.linearalgebra;

import java.lang.reflect.Array;
import java.security.SecureRandom;

public class GF2Matrix extends Matrix {
    private int length;
    private int[][] matrix;

    public GF2Matrix(int v, char c) {
    }

    public GF2Matrix(int v, char c, SecureRandom secureRandom0) {
        if(v > 0) {
            switch(c) {
                case 73: {
                    this.assignUnitMatrix(v);
                    return;
                }
                case 76: {
                    this.assignRandomLowerTriangularMatrix(v, secureRandom0);
                    return;
                }
                case 82: {
                    this.assignRandomRegularMatrix(v, secureRandom0);
                    return;
                }
                case 85: {
                    this.assignRandomUpperTriangularMatrix(v, secureRandom0);
                    return;
                }
                case 90: {
                    break;
                }
                default: {
                    throw new ArithmeticException("Unknown matrix type.");
                }
            }
            this.assignZeroMatrix(v, v);
            return;
        }
        throw new ArithmeticException("Size of matrix is non-positive.");
    }

    private GF2Matrix(int v, int v1) {
    }

    public GF2Matrix(int v, int[][] arr2_v) {
    }

    public GF2Matrix(GF2Matrix gF2Matrix0) {
    }

    public GF2Matrix(byte[] arr_b) {
    }

    private static void addToRow(int[] arr_v, int[] arr_v1, int v) {
    }

    private void assignRandomLowerTriangularMatrix(int v, SecureRandom secureRandom0) {
    }

    private void assignRandomRegularMatrix(int v, SecureRandom secureRandom0) {
    }

    private void assignRandomUpperTriangularMatrix(int v, SecureRandom secureRandom0) {
    }

    private void assignUnitMatrix(int v) {
    }

    private void assignZeroMatrix(int v, int v1) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Matrix
    public Matrix computeInverse() {
        Class class0 = int.class;
        if(this.numRows == this.numColumns) {
            int[][] arr2_v = (int[][])Array.newInstance(class0, new int[]{this.numRows, this.length});
            for(int v = this.numRows - 1; v >= 0; --v) {
                arr2_v[v] = IntUtils.clone(this.matrix[v]);
            }
            int[][] arr2_v1 = (int[][])Array.newInstance(class0, new int[]{this.numRows, this.length});
            for(int v1 = this.numRows - 1; v1 >= 0; --v1) {
                arr2_v1[v1][v1 >> 5] = 1 << (v1 & 0x1F);
            }
            int v2 = 0;
            while(v2 < this.numRows) {
                int v3 = 1 << (v2 & 0x1F);
                if((arr2_v[v2][v2 >> 5] & v3) == 0) {
                    int v4 = v2 + 1;
                    int v5 = 0;
                    while(v4 < this.numRows) {
                        if((arr2_v[v4][v2 >> 5] & v3) != 0) {
                            GF2Matrix.swapRows(arr2_v, v2, v4);
                            GF2Matrix.swapRows(arr2_v1, v2, v4);
                            v4 = this.numRows;
                            v5 = 1;
                        }
                        ++v4;
                    }
                    if(v5 != 0) {
                        goto label_30;
                    }
                    throw new ArithmeticException("Matrix is not invertible.");
                }
            label_30:
                for(int v6 = this.numRows - 1; v6 >= 0; --v6) {
                    if(v6 != v2 && (arr2_v[v6][v2 >> 5] & v3) != 0) {
                        GF2Matrix.addToRow(arr2_v[v2], arr2_v[v6], v2 >> 5);
                        GF2Matrix.addToRow(arr2_v1[v2], arr2_v1[v6], 0);
                    }
                }
                ++v2;
            }
            return new GF2Matrix(this.numColumns, arr2_v1);
        }
        throw new ArithmeticException("Matrix is not invertible.");
    }

    public Matrix computeTranspose() {
    }

    public static GF2Matrix[] createRandomRegularMatrixAndItsInverse(int v, SecureRandom secureRandom0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public GF2Matrix extendLeftCompactForm() {
    }

    public GF2Matrix extendRightCompactForm() {
        int v5;
        GF2Matrix gF2Matrix0 = new GF2Matrix(this.numRows, this.numRows + this.numColumns);
        int v = this.numRows >> 5;
        int v1 = this.numRows & 0x1F;
        for(int v2 = this.numRows - 1; v2 >= 0; --v2) {
            int[][] arr2_v = gF2Matrix0.matrix;
            int[] arr_v = arr2_v[v2];
            arr_v[v2 >> 5] |= 1 << (v2 & 0x1F);
            int v3 = 0;
            if(v1 == 0) {
                System.arraycopy(this.matrix[v2], 0, arr2_v[v2], v, this.length);
            }
            else {
                int v4;
                for(v4 = v; true; ++v4) {
                    v5 = this.length;
                    if(v3 >= v5 - 1) {
                        break;
                    }
                    int v6 = this.matrix[v2][v3];
                    int[][] arr2_v1 = gF2Matrix0.matrix;
                    int[] arr_v1 = arr2_v1[v2];
                    arr_v1[v4] |= v6 << v1;
                    int[] arr_v2 = arr2_v1[v2];
                    arr_v2[v4 + 1] |= v6 >>> 0x20 - v1;
                    ++v3;
                }
                int v7 = this.matrix[v2][v5 - 1];
                int[][] arr2_v2 = gF2Matrix0.matrix;
                int[] arr_v3 = arr2_v2[v2];
                arr_v3[v4] |= v7 << v1;
                if(v4 + 1 < gF2Matrix0.length) {
                    int[] arr_v4 = arr2_v2[v2];
                    arr_v4[v4 + 1] |= v7 >>> 0x20 - v1;
                }
            }
        }
        return gF2Matrix0;
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Matrix
    public byte[] getEncoded() {
    }

    public double getHammingWeight() {
    }

    public int[][] getIntArray() {
    }

    public GF2Matrix getLeftSubMatrix() {
    }

    public int getLength() {
    }

    public GF2Matrix getRightSubMatrix() {
    }

    public int[] getRow(int v) {
    }

    @Override
    public int hashCode() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Matrix
    public boolean isZero() {
    }

    public Matrix leftMultiply(Permutation permutation0) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Matrix
    public Vector leftMultiply(Vector vector0) {
    }

    public Vector leftMultiplyLeftCompactForm(Vector vector0) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Matrix
    public Matrix rightMultiply(Matrix matrix0) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Matrix
    public Matrix rightMultiply(Permutation permutation0) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Matrix
    public Vector rightMultiply(Vector vector0) {
    }

    public Vector rightMultiplyRightCompactForm(Vector vector0) {
    }

    private static void swapRows(int[][] arr2_v, int v, int v1) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Matrix
    public String toString() {
    }
}

