package org.bouncycastle.math.ec.endo;

import java.math.BigInteger;

public class GLVTypeBParameters {
    protected final BigInteger beta;
    protected final int bits;
    protected final BigInteger g1;
    protected final BigInteger g2;
    protected final BigInteger lambda;
    protected final BigInteger v1A;
    protected final BigInteger v1B;
    protected final BigInteger v2A;
    protected final BigInteger v2B;

    public GLVTypeBParameters(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger[] arr_bigInteger, BigInteger[] arr_bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3, int v) {
    }

    private static void checkVector(BigInteger[] arr_bigInteger, String s) {
        if(arr_bigInteger != null && arr_bigInteger.length == 2 && arr_bigInteger[0] != null && arr_bigInteger[1] != null) {
            return;
        }
        throw new IllegalArgumentException("\'" + s + "\' must consist of exactly 2 (non-null) values");
    }

    public BigInteger getBeta() {
        return this.beta;
    }

    public int getBits() {
    }

    public BigInteger getG1() {
    }

    public BigInteger getG2() {
    }

    public BigInteger getLambda() {
    }

    public BigInteger[] getV1() {
        return new BigInteger[]{this.v1A, this.v1B};
    }

    public BigInteger getV1A() {
        return this.v1A;
    }

    public BigInteger getV1B() {
    }

    public BigInteger[] getV2() {
    }

    public BigInteger getV2A() {
    }

    public BigInteger getV2B() {
    }
}

