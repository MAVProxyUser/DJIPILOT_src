package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.params.RSAKeyGenerationParameters;

public class RSAKeyPairGenerator implements AsymmetricCipherKeyPairGenerator {
    private static final BigInteger ONE;
    private int iterations;
    private RSAKeyGenerationParameters param;

    static {
    }

    protected BigInteger chooseRandomPrime(int v, BigInteger bigInteger0, BigInteger bigInteger1) {
        int v1 = 0;
        while(v1 != v * 5) {
            BigInteger bigInteger2 = new BigInteger(v, 1, this.param.getRandom());
            if((bigInteger2.mod(bigInteger0).equals(RSAKeyPairGenerator.ONE)) || bigInteger2.multiply(bigInteger2).compareTo(bigInteger1) < 0 || !this.isProbablePrime(bigInteger2) || !bigInteger0.gcd(bigInteger2.subtract(RSAKeyPairGenerator.ONE)).equals(RSAKeyPairGenerator.ONE)) {
                ++v1;
                continue;
            }
            return bigInteger2;
        }
        throw new IllegalStateException("unable to generate prime number for RSA key");
    }

    @Override  // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public AsymmetricCipherKeyPair generateKeyPair() {
    }

    private static int getNumberOfIterations(int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public void init(KeyGenerationParameters keyGenerationParameters0) {
    }

    protected boolean isProbablePrime(BigInteger bigInteger0) {
    }
}

