package kotlin.random;

import java.util.Random;

final class KotlinRandom extends Random {
    private final kotlin.random.Random impl;
    private boolean seedInitialized;

    public KotlinRandom(kotlin.random.Random random0) {
    }

    public final kotlin.random.Random erP() {
        return this.impl;
    }

    @Override
    protected int next(int v) {
        return this.impl.YG(v);
    }

    @Override
    public boolean nextBoolean() {
        return this.impl.nextBoolean();
    }

    @Override
    public void nextBytes(byte[] arr_b) {
    }

    @Override
    public double nextDouble() {
        return this.impl.nextDouble();
    }

    @Override
    public float nextFloat() {
    }

    @Override
    public int nextInt() {
    }

    @Override
    public int nextInt(int v) {
    }

    @Override
    public long nextLong() {
    }

    @Override
    public void setSeed(long v) {
    }
}

