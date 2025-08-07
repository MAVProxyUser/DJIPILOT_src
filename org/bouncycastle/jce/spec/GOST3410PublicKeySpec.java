package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.KeySpec;

public class GOST3410PublicKeySpec implements KeySpec {
    private BigInteger a;
    private BigInteger p;
    private BigInteger q;
    private BigInteger y;

    public GOST3410PublicKeySpec(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3) {
    }

    public BigInteger getA() {
        return this.a;
    }

    public BigInteger getP() {
    }

    public BigInteger getQ() {
        return this.q;
    }

    public BigInteger getY() {
    }
}

