package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class ElGamalPrivateKeyParameters extends ElGamalKeyParameters {
    private BigInteger x;

    public ElGamalPrivateKeyParameters(BigInteger bigInteger0, ElGamalParameters elGamalParameters0) {
        super(true, elGamalParameters0);
        this.x = bigInteger0;
    }

    @Override  // org.bouncycastle.crypto.params.ElGamalKeyParameters
    public boolean equals(Object object0) {
    }

    public BigInteger getX() {
    }

    @Override  // org.bouncycastle.crypto.params.ElGamalKeyParameters
    public int hashCode() {
    }
}

