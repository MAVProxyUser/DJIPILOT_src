package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

public class ElGamalParameterSpec implements AlgorithmParameterSpec {
    private BigInteger g;
    private BigInteger p;

    public ElGamalParameterSpec(BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    public BigInteger getG() {
    }

    public BigInteger getP() {
        return this.p;
    }
}

