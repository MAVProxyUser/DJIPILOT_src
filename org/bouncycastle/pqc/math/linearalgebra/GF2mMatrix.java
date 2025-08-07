package org.bouncycastle.pqc.math.linearalgebra;

import java.lang.reflect.Array;

public class GF2mMatrix extends Matrix {
    protected GF2mField field;
    protected int[][] matrix;

    public GF2mMatrix(GF2mField gF2mField0, byte[] arr_b) {
    }

    protected GF2mMatrix(GF2mField gF2mField0, int[][] arr2_v) {
    }

    public GF2mMatrix(GF2mMatrix gF2mMatrix0) {
        this.numRows = gF2mMatrix0.numRows;
        this.numColumns = gF2mMatrix0.numColumns;
        this.field = gF2mMatrix0.field;
        this.matrix = new int[this.numRows][];
        for(int v = 0; v < this.numRows; ++v) {
            int[][] arr2_v = this.matrix;
            arr2_v[v] = IntUtils.clone(gF2mMatrix0.matrix[v]);
        }
    }

    private void addToRow(int[] arr_v, int[] arr_v1) {
        for(int v = arr_v1.length - 1; v >= 0; --v) {
            arr_v1[v] = this.field.add(arr_v[v], arr_v1[v]);
        }
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Matrix
    public Matrix computeInverse() {
        Class class0 = int.class;
        if(this.numRows == this.numColumns) {
            int[][] arr2_v = (int[][])Array.newInstance(class0, new int[]{this.numRows, this.numRows});
            for(int v = this.numRows - 1; v >= 0; --v) {
                arr2_v[v] = IntUtils.clone(this.matrix[v]);
            }
            int[][] arr2_v1 = (int[][])Array.newInstance(class0, new int[]{this.numRows, this.numRows});
            for(int v1 = this.numRows - 1; v1 >= 0; --v1) {
                arr2_v1[v1][v1] = 1;
            }
            int v2 = 0;
            while(v2 < this.numRows) {
                if(arr2_v[v2][v2] == 0) {
                    int v3 = v2 + 1;
                    int v4 = 0;
                    while(v3 < this.numRows) {
                        if(arr2_v[v3][v2] != 0) {
                            GF2mMatrix.swapColumns(arr2_v, v2, v3);
                            GF2mMatrix.swapColumns(arr2_v1, v2, v3);
                            v3 = this.numRows;
                            v4 = 1;
                        }
                        ++v3;
                    }
                    if(v4 != 0) {
                        goto label_29;
                    }
                    throw new ArithmeticException("Matrix is not invertible.");
                }
            label_29:
                int v5 = this.field.inverse(arr2_v[v2][v2]);
                this.multRowWithElementThis(arr2_v[v2], v5);
                this.multRowWithElementThis(arr2_v1[v2], v5);
                for(int v6 = 0; v6 < this.numRows; ++v6) {
                    if(v6 != v2) {
                        int v7 = arr2_v[v6][v2];
                        if(v7 != 0) {
                            int[] arr_v = this.multRowWithElement(arr2_v[v2], v7);
                            int[] arr_v1 = this.multRowWithElement(arr2_v1[v2], v7);
                            this.addToRow(arr_v, arr2_v[v6]);
                            this.addToRow(arr_v1, arr2_v1[v6]);
                        }
                    }
                }
                ++v2;
            }
            return new GF2mMatrix(this.field, arr2_v1);
        }
        throw new ArithmeticException("Matrix is not invertible.");
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Matrix
    public byte[] getEncoded() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Matrix
    public boolean isZero() {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Matrix
    public Vector leftMultiply(Vector vector0) {
    }

    private int[] multRowWithElement(int[] arr_v, int v) {
    }

    private void multRowWithElementThis(int[] arr_v, int v) {
        for(int v1 = arr_v.length - 1; v1 >= 0; --v1) {
            arr_v[v1] = this.field.mult(arr_v[v1], v);
        }
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Matrix
    public Matrix rightMultiply(Matrix matrix0) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Matrix
    public Matrix rightMultiply(Permutation permutation0) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Matrix
    public Vector rightMultiply(Vector vector0) {
        throw new RuntimeException("Not implemented.");
    }

    private static void swapColumns(int[][] arr2_v, int v, int v1) {
    }

    @Override  // org.bouncycastle.pqc.math.linearalgebra.Matrix
    public String toString() {
    }
}

