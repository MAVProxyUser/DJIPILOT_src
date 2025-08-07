package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.KeyGenerationParameters;

public class RSAKeyGenerationParameters extends KeyGenerationParameters {
    private int certainty;
    private BigInteger publicExponent;

    public RSAKeyGenerationParameters(BigInteger bigInteger0, SecureRandom secureRandom0, int v, int v1) {
    }

    public int getCertainty() {
    }

    public BigInteger getPublicExponent() {
    }
}

