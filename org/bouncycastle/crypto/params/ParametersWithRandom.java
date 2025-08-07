package org.bouncycastle.crypto.params;

import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;

public class ParametersWithRandom implements CipherParameters {
    private CipherParameters parameters;
    private SecureRandom random;

    public ParametersWithRandom(CipherParameters cipherParameters0) {
    }

    public ParametersWithRandom(CipherParameters cipherParameters0, SecureRandom secureRandom0) {
    }

    public CipherParameters getParameters() {
    }

    public SecureRandom getRandom() {
    }
}

