package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class RSAPrivateCrtKeyParameters extends RSAKeyParameters {
    private BigInteger dP;
    private BigInteger dQ;
    private BigInteger e;
    private BigInteger p;
    private BigInteger q;
    private BigInteger qInv;

    public RSAPrivateCrtKeyParameters(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7) {
    }

    public BigInteger getDP() {
    }

    public BigInteger getDQ() {
    }

    public BigInteger getP() {
    }

    public BigInteger getPublicExponent() {
    }

    public BigInteger getQ() {
        return this.q;
    }

    public BigInteger getQInv() {
    }
}

