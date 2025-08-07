package org.bouncycastle.crypto.prng;

public class ReversedWindowGenerator implements RandomGenerator {
    private final RandomGenerator generator;
    private byte[] window;
    private int windowCount;

    public ReversedWindowGenerator(RandomGenerator randomGenerator0, int v) {
    }

    @Override  // org.bouncycastle.crypto.prng.RandomGenerator
    public void addSeedMaterial(long v) {
        synchronized(this) {
            this.windowCount = 0;
            this.generator.addSeedMaterial(v);
            return;
        }
    }

    @Override  // org.bouncycastle.crypto.prng.RandomGenerator
    public void addSeedMaterial(byte[] arr_b) {
    }

    private void doNextBytes(byte[] arr_b, int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.prng.RandomGenerator
    public void nextBytes(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.prng.RandomGenerator
    public void nextBytes(byte[] arr_b, int v, int v1) {
    }
}

