package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class ElGamalPublicKeyParameters extends ElGamalKeyParameters {
    private BigInteger y;

    public ElGamalPublicKeyParameters(BigInteger bigInteger0, ElGamalParameters elGamalParameters0) {
    }

    @Override  // org.bouncycastle.crypto.params.ElGamalKeyParameters
    public boolean equals(Object object0) {
    }

    public BigInteger getY() {
        return this.y;
    }

    @Override  // org.bouncycastle.crypto.params.ElGamalKeyParameters
    public int hashCode() {
    }
}

