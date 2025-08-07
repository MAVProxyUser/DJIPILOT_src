package org.bouncycastle.jce.spec;

import java.math.BigInteger;

public class ECPrivateKeySpec extends ECKeySpec {
    private BigInteger d;

    public ECPrivateKeySpec(BigInteger bigInteger0, ECParameterSpec eCParameterSpec0) {
        super(eCParameterSpec0);
        this.d = bigInteger0;
    }

    public BigInteger getD() {
    }
}

