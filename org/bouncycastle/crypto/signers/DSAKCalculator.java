package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;

public interface DSAKCalculator {
    void init(BigInteger arg1, BigInteger arg2, byte[] arg3);

    void init(BigInteger arg1, SecureRandom arg2);

    boolean isDeterministic();

    BigInteger nextK();
}

