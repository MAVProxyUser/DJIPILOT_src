package org.bouncycastle.crypto.prng;

public interface RandomGenerator {
    void addSeedMaterial(long arg1);

    void addSeedMaterial(byte[] arg1);

    void nextBytes(byte[] arg1);

    void nextBytes(byte[] arg1, int arg2, int arg3);
}

