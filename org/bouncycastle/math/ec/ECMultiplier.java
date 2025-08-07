package org.bouncycastle.math.ec;

import java.math.BigInteger;

public interface ECMultiplier {
    ECPoint multiply(ECPoint arg1, BigInteger arg2);
}

