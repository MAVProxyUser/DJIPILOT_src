package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class GOST3410PublicKeyParameters extends GOST3410KeyParameters {
    private BigInteger y;

    public GOST3410PublicKeyParameters(BigInteger bigInteger0, GOST3410Parameters gOST3410Parameters0) {
        super(false, gOST3410Parameters0);
        this.y = bigInteger0;
    }

    public BigInteger getY() {
    }
}

