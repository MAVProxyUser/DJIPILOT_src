package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class ECPrivateKeyParameters extends ECKeyParameters {
    BigInteger d;

    public ECPrivateKeyParameters(BigInteger bigInteger0, ECDomainParameters eCDomainParameters0) {
        super(true, eCDomainParameters0);
        this.d = bigInteger0;
    }

    public BigInteger getD() {
    }
}

