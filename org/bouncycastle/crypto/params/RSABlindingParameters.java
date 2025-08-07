package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

public class RSABlindingParameters implements CipherParameters {
    private BigInteger blindingFactor;
    private RSAKeyParameters publicKey;

    public RSABlindingParameters(RSAKeyParameters rSAKeyParameters0, BigInteger bigInteger0) {
    }

    public BigInteger getBlindingFactor() {
    }

    public RSAKeyParameters getPublicKey() {
    }
}

