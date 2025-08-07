package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.params.DHParameters;

public class DHParametersGenerator {
    private static final BigInteger TWO;
    private int certainty;
    private SecureRandom random;
    private int size;

    static {
        DHParametersGenerator.TWO = BigInteger.valueOf(2L);
    }

    public DHParameters generateParameters() {
    }

    public void init(int v, int v1, SecureRandom secureRandom0) {
    }
}

