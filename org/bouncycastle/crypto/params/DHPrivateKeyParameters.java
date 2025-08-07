package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class DHPrivateKeyParameters extends DHKeyParameters {
    private BigInteger x;

    public DHPrivateKeyParameters(BigInteger bigInteger0, DHParameters dHParameters0) {
    }

    @Override  // org.bouncycastle.crypto.params.DHKeyParameters
    public boolean equals(Object object0) {
        return !(object0 instanceof DHPrivateKeyParameters) ? false : (((DHPrivateKeyParameters)object0).getX().equals(this.x)) && (super.equals(object0));
    }

    public BigInteger getX() {
    }

    @Override  // org.bouncycastle.crypto.params.DHKeyParameters
    public int hashCode() {
        return this.x.hashCode() ^ super.hashCode();
    }
}

