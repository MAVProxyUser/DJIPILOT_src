package org.bouncycastle.crypto.params;

import java.security.SecureRandom;
import org.bouncycastle.crypto.KeyGenerationParameters;

public class DHKeyGenerationParameters extends KeyGenerationParameters {
    private DHParameters params;

    public DHKeyGenerationParameters(SecureRandom secureRandom0, DHParameters dHParameters0) {
    }

    public DHParameters getParameters() {
    }

    static int getStrength(DHParameters dHParameters0) {
        return dHParameters0.getL() == 0 ? dHParameters0.getP().bitLength() : dHParameters0.getL();
    }
}

