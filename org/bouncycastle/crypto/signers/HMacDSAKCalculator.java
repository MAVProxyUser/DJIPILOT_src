package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.macs.HMac;

public class HMacDSAKCalculator implements DSAKCalculator {
    private final byte[] K;
    private final byte[] V;
    private static final BigInteger ZERO;
    private final HMac hMac;
    private BigInteger n;

    static {
    }

    public HMacDSAKCalculator(Digest digest0) {
    }

    private BigInteger bitsToInt(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.signers.DSAKCalculator
    public void init(BigInteger bigInteger0, BigInteger bigInteger1, byte[] arr_b) {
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

