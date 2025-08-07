package kotlin.random;

import java.util.Random;

public final class FallbackThreadLocalRandom.implStorage.1 extends ThreadLocal {
    protected Random erO() {
        return new Random();
    }

    @Override
    public Object initialValue() {
    }
}

