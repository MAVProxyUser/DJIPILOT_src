package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class NaccacheSternKeyParameters extends AsymmetricKeyParameter {
    private BigInteger g;
    int lowerSigmaBound;
    private BigInteger n;

    public NaccacheSternKeyParameters(boolean z, BigInteger bigInteger0, BigInteger bigInteger1, int v) {
    }

    public BigInteger getG() {
        return this.g;
    }

    public int getLowerSigmaBound() {
    }

    public BigInteger getModulus() {
    }
}

