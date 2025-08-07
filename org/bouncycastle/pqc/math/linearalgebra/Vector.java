package org.bouncycastle.pqc.math.linearalgebra;

public abstract class Vector {
    protected int length;

    public abstract Vector add(Vector arg1);

    @Override
    public abstract boolean equals(Object arg1);

    public abstract byte[] getEncoded();

    public final int getLength() {
        return this.length;
    }

    @Override
    public abstract int hashCode();

    public abstract boolean isZero();

    public abstract Vector multiply(Permutation arg1);

    @Override
    public abstract String toString();
}

