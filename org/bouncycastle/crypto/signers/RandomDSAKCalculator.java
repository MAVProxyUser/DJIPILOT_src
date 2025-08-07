package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;

public class RandomDSAKCalculator implements DSAKCalculator {
    private static final BigInteger ZERO;
    private BigInteger q;
    private SecureRandom random;

    static {
    }

    @Override  // org.bouncycastle.crypto.signers.DSAKCalculator
    public void init(BigInteger bigInteger0, BigInteger bigInteger1, byte[] arr_b) {
        throw new IllegalStateException("Operation not supported");
    }

    @Override  // org.bouncycastle.crypto.signers.DSAKCalculator
    public void init(BigInteger bigInteger0, SecureRandom secureRandom0) {
    }

    @Override  // org.bouncycastle.crypto.signers.DSAKCalculator
    public boolean isDeterministic() {
    }

    @Override  // org.bouncycastle.crypto.signers.DSAKCalculator
    public BigInteger nextK() {
    }
}

