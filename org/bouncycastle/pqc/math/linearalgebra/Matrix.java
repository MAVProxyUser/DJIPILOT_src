package org.bouncycastle.pqc.math.linearalgebra;

public abstract class Matrix {
    public static final char MATRIX_TYPE_RANDOM_LT;
    public static final char MATRIX_TYPE_RANDOM_REGULAR;
    public static final char MATRIX_TYPE_RANDOM_UT;
    public static final char MATRIX_TYPE_UNIT;
    public static final char MATRIX_TYPE_ZERO;
    protected int numColumns;
    protected int numRows;

    public abstract Matrix computeInverse();

    public abstract byte[] getEncoded();

    public int getNumColumns() {
    }

    public int getNumRows() {
        return this.numRows;
    }

    public abstract boolean isZero();

    public abstract Vector leftMultiply(Vector arg1);

    public abstract Matrix rightMultiply(Matrix arg1);

    public abstract Matrix rightMultiply(Permutation arg1);

    public abstract Vector rightMultiply(Vector arg1);

    @Override
    public abstract String toString();
}

