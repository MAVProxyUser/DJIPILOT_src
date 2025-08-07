package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.params.DSAKeyParameters;

public class DSASigner implements DSA {
    private final DSAKCalculator kCalculator;
    private DSAKeyParameters key;
    private SecureRandom random;

    public DSASigner() {
    }

    public DSASigner(DSAKCalculator dSAKCalculator0) {
    }

    private BigInteger calculateE(BigInteger bigInteger0, byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.DSA
    public BigInteger[] generateSignature(byte[] arr_b) {
    }

    private BigInteger getRandomizer(BigInteger bigInteger0, SecureRandom secureRandom0) {
    }

    @Override  // org.bouncycastle.crypto.DSA
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    protected SecureRandom initSecureRandom(boolean z, SecureRandom secureRandom0) {
    }

    @Override  // org.bouncycastle.crypto.DSA
    public boolean verifySignature(byte[] arr_b, BigInteger bigInteger0, BigInteger bigInteger1) {
    }
}

