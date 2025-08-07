package dagger.internal;

import dagger.Lazy;
import javax.inject.Provider;

public final class DoubleCheck implements Lazy, Provider {
    static final boolean $assertionsDisabled;
    private static final Object UNINITIALIZED;
    private volatile Provider iRB;
    private volatile Object instance;

    static {
        DoubleCheck.UNINITIALIZED = new Object();
    }

    private DoubleCheck(Provider provider0) {
    }

    public static Object Kkkkkkkkkkkkkkk(Object object0, Object object1) {
    }

    public static Lazy Wwwwwwwwwwwww(Provider provider0) {
    }

    public static Provider Wwwwwwwwwwwwww(Provider provider0) {
    }

    @Override  // dagger.Lazy, javax.inject.Provider
    public Object get() {
    }
}

