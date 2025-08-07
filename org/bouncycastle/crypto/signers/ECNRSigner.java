package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.params.ECKeyParameters;

public class ECNRSigner implements DSA {
    private boolean forSigning;
    private ECKeyParameters key;
    private SecureRandom random;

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

