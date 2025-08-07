package org.bouncycastle.crypto.params;

import java.security.SecureRandom;

public class DSAParameterGenerationParameters {
    public static final int DIGITAL_SIGNATURE_USAGE;
    public static final int KEY_ESTABLISHMENT_USAGE;
    private final int certainty;
    private final int l;
    private final int n;
    private final SecureRandom random;
    private final int usageIndex;

    public DSAParameterGenerationParameters(int v, int v1, int v2, SecureRandom secureRandom0) {
    }

    public DSAParameterGenerationParameters(int v, int v1, int v2, SecureRandom secureRandom0, int v3) {
    }

    public int getCertainty() {
    }

    public int getL() {
    }

    public int getN() {
    }

    public SecureRandom getRandom() {
    }

    public int getUsageIndex() {
    }
}

