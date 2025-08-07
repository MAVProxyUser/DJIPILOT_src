package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class DSAPublicKeyParameters extends DSAKeyParameters {
    private static final BigInteger ONE;
    private static final BigInteger TWO;
    private BigInteger y;

    static {
    }

    public DSAPublicKeyParameters(BigInteger bigInteger0, DSAParameters dSAParameters0) {
    }

    public BigInteger getY() {
    }

    private BigInteger validate(BigInteger bigInteger0, DSAParameters dSAParameters0) {
        if(dSAParameters0 != null) {
            if(DSAPublicKeyParameters.TWO.compareTo(bigInteger0) <= 0 && dSAParameters0.getP().subtract(DSAPublicKeyParameters.TWO).compareTo(bigInteger0) >= 0 && (DSAPublicKeyParameters.ONE.equals(bigInteger0.modPow(dSAParameters0.getQ(), dSAParameters0.getP())))) {
                return bigInteger0;
            }
            throw new IllegalArgumentException("y value does not appear to be in correct group");
        }
        return bigInteger0;
    }
}

