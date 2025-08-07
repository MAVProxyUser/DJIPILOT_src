package org.bouncycastle.math.ec;

import java.math.BigInteger;

public abstract class AbstractECMultiplier implements ECMultiplier {
    @Override  // org.bouncycastle.math.ec.ECMultiplier
    public ECPoint multiply(ECPoint eCPoint0, BigInteger bigInteger0) {
    }

    protected abstract ECPoint multiplyPositive(ECPoint arg1, BigInteger arg2);
}

