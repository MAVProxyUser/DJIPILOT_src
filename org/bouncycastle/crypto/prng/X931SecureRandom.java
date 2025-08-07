package org.bouncycastle.crypto.prng;

import java.security.SecureRandom;

public class X931SecureRandom extends SecureRandom {
    private final X931RNG drbg;
    private final boolean predictionResistant;
    private final SecureRandom randomSource;

    X931SecureRandom(SecureRandom secureRandom0, X931RNG x931RNG0, boolean z) {
    }

    @Override
    public byte[] generateSeed(int v) {
        return EntropyUtil.generateSeed(this.drbg.getEntropySource(), v);
    }

    @Override
    public void nextBytes(byte[] arr_b) {
    }

    @Override
    public void setSeed(long v) {
    }

    @Override
    public void setSeed(byte[] arr_b) {
    }
}

