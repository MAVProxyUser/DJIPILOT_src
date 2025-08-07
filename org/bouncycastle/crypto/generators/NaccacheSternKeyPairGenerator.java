package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Vector;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.params.NaccacheSternKeyGenerationParameters;

public class NaccacheSternKeyPairGenerator implements AsymmetricCipherKeyPairGenerator {
    private static final BigInteger ONE;
    private NaccacheSternKeyGenerationParameters param;
    private static int[] smallPrimes;

    static {
    }

    private static Vector findFirstPrimes(int v) {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public AsymmetricCipherKeyPair generateKeyPair() {
    }

    private static BigInteger generatePrime(int v, int v1, SecureRandom secureRandom0) {
    }

    private static int getInt(SecureRandom secureRandom0, int v) {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public void init(KeyGenerationParameters keyGenerationParameters0) {
        this.param = (NaccacheSternKeyGenerationParameters)keyGenerationParameters0;
    }

    private static Vector permuteList(Vector vector0, SecureRandom secureRandom0) {
    }
}

