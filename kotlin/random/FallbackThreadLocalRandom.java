package kotlin.random;

import java.util.Random;

public final class FallbackThreadLocalRandom extends AbstractPlatformRandom {
    private final FallbackThreadLocalRandom.implStorage.1 nzO;

    public FallbackThreadLocalRandom() {
        this.nzO = new FallbackThreadLocalRandom.implStorage.1();
    }

    @Override  // kotlin.random.AbstractPlatformRandom
    public Random erN() {
    }
}

