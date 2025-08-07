package org.bouncycastle.crypto.prng;

import java.security.SecureRandom;
import org.bouncycastle.crypto.prng.drbg.SP80090DRBG;

public class SP800SecureRandom extends SecureRandom {
    private SP80090DRBG drbg;
    private final DRBGProvider drbgProvider;
    private final EntropySource entropySource;
    private final boolean predictionResistant;
    private final SecureRandom randomSource;

    SP800SecureRandom(SecureRandom secureRandom0, EntropySource entropySource0, DRBGProvider dRBGProvider0, boolean z) {
        this.randomSource = secureRandom0;
        this.entropySource = entropySource0;
        this.drbgProvider = dRBGProvider0;
        this.predictionResistant = z;
    }

    @Override
    public byte[] generateSeed(int v) {
    }

    @Override
    public void nextBytes(byte[] arr_b) {
    }

    public void reseed(byte[] arr_b) {
    }

    @Override
    public void setSeed(long v) {
    }

    @Override
    public void setSeed(byte[] arr_b) {
    }
}

