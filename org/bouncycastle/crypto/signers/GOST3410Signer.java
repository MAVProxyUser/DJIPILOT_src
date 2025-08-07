package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.params.GOST3410KeyParameters;

public class GOST3410Signer implements DSA {
    GOST3410KeyParameters key;
    SecureRandom random;

    @Override  // org.bouncycastle.crypto.DSA
    public BigInteger[] generateSignature(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.DSA
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.DSA
    public boolean verifySignature(byte[] arr_b, BigInteger bigInteger0, BigInteger bigInteger1) {
    }
}

