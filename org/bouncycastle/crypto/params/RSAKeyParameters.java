package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class RSAKeyParameters extends AsymmetricKeyParameter {
    private static final BigInteger ONE;
    private BigInteger exponent;
    private BigInteger modulus;

    static {
    }

    public RSAKeyParameters(boolean z, BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    public BigInteger getExponent() {
    }

    public BigInteger getModulus() {
        return this.modulus;
    }

    private BigInteger validate(BigInteger bigInteger0) {
    }
}

