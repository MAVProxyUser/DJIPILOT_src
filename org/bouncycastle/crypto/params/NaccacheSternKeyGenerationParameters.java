package org.bouncycastle.crypto.params;

import java.security.SecureRandom;
import org.bouncycastle.crypto.KeyGenerationParameters;

public class NaccacheSternKeyGenerationParameters extends KeyGenerationParameters {
    private int certainty;
    private int cntSmallPrimes;
    private boolean debug;

    public NaccacheSternKeyGenerationParameters(SecureRandom secureRandom0, int v, int v1, int v2) {
    }

    public NaccacheSternKeyGenerationParameters(SecureRandom secureRandom0, int v, int v1, int v2, boolean z) {
    }

    public int getCertainty() {
    }

    public int getCntSmallPrimes() {
    }

    public boolean isDebug() {
        return this.debug;
    }
}

