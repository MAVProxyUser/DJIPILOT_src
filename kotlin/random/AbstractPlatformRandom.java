package kotlin.random;

import kotlin.jvm.internal.Intrinsics;

public abstract class AbstractPlatformRandom extends Random {
    @Override  // kotlin.random.Random
    public int YG(int v) {
    }

    @Override  // kotlin.random.Random
    public byte[] aA(byte[] arr_b) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b, "array");
        this.erN().nextBytes(arr_b);
        return arr_b;
    }

    public abstract java.util.Random erN();

    @Override  // kotlin.random.Random
    public boolean nextBoolean() {
    }

    @Override  // kotlin.random.Random
    public double nextDouble() {
        return this.erN().nextDouble();
    }

    @Override  // kotlin.random.Random
    public float nextFloat() {
    }

    @Override  // kotlin.random.Random
    public int nextInt() {
        return this.erN().nextInt();
    }

    @Override  // kotlin.random.Random
    public int nextInt(int v) {
    }

    @Override  // kotlin.random.Random
    public long nextLong() {
    }
}

