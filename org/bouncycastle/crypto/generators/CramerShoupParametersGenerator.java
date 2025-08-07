package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.crypto.params.CramerShoupParameters;
import org.bouncycastle.crypto.params.DHParameters;

public class CramerShoupParametersGenerator {
    static class ParametersHelper {
        private static final BigInteger TWO;

        static {
            ParametersHelper.TWO = BigInteger.valueOf(2L);
        }

        static BigInteger[] generateSafePrimes(int v, int v1, SecureRandom secureRandom0) {
        }

        static BigInteger selectGenerator(BigInteger bigInteger0, SecureRandom secureRandom0) {
        }
    }

    private static final BigInteger ONE;
    private int certainty;
    private SecureRandom random;
    private int size;

    static {
    }

    static BigInteger access$000() {
    }

    public CramerShoupParameters generateParameters() {
        BigInteger bigInteger2;
        BigInteger bigInteger0 = ParametersHelper.generateSafePrimes(this.size, this.certainty, this.random)[1];
        BigInteger bigInteger1 = ParametersHelper.selectGenerator(bigInteger0, this.random);
        do {
            bigInteger2 = ParametersHelper.selectGenerator(bigInteger0, this.random);
        }
        while(bigInteger1.equals(bigInteger2));
        return new CramerShoupParameters(bigInteger0, bigInteger1, bigInteger2, new SHA256Digest());
    }

    public CramerShoupParameters generateParameters(DHParameters dHParameters0) {
        BigInteger bigInteger2;
        BigInteger bigInteger0 = dHParameters0.getP();
        BigInteger bigInteger1 = dHParameters0.getG();
        do {
            bigInteger2 = ParametersHelper.selectGenerator(bigInteger0, this.random);
        }
        while(bigInteger1.equals(bigInteger2));
        return new CramerShoupParameters(bigInteger0, bigInteger1, bigInteger2, new SHA256Digest());
    }

    public void init(int v, int v1, SecureRandom secureRandom0) {
    }
}

