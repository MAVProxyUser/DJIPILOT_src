package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class SRP6GroupParameters {
    private BigInteger N;
    private BigInteger g;

    public SRP6GroupParameters(BigInteger bigInteger0, BigInteger bigInteger1) {
        this.N = bigInteger0;
        this.g = bigInteger1;
    }

    public BigInteger getG() {
    }

    public BigInteger getN() {
    }
}

