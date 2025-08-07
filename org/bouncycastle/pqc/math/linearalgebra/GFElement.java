package org.bouncycastle.pqc.math.linearalgebra;

import java.math.BigInteger;

public interface GFElement {
    GFElement add(GFElement arg1) throws RuntimeException;

    void addToThis(GFElement arg1) throws RuntimeException;

    @Override
    Object clone();

    @Override
    boolean equals(Object arg1);

    @Override
    int hashCode();

    GFElement invert() throws ArithmeticException;

    boolean isOne();

    boolean isZero();

    GFElement multiply(GFElement arg1) throws RuntimeException;

    void multiplyThisBy(GFElement arg1) throws RuntimeException;

    GFElement subtract(GFElement arg1) throws RuntimeException;

    void subtractFromThis(GFElement arg1);

    byte[] toByteArray();

    BigInteger toFlexiBigInt();

    @Override
    String toString();

    String toString(int arg1);
}

