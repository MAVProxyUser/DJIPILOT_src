package dagger.internal;

import javax.inject.Provider;

public final class SingleCheck implements Provider {
    static final boolean $assertionsDisabled;
    private static final Object UNINITIALIZED;
    private volatile Provider iRB;
    private volatile Object instance;

    static {
    }

    private SingleCheck(Provider provider0) {
    }

    public static Provider Wwwwwwwwwwwwww(Provider provider0) {
    }

    @Override  // javax.inject.Provider
    public Object get() {
        Object object0 = this.instance;
        if(object0 == SingleCheck.UNINITIALIZED) {
            Provider provider0 = this.iRB;
            if(provider0 == null) {
                return this.instance;
            }
            object0 = provider0.get();
            this.instance = object0;
            this.iRB = null;
        }
        return object0;
    }
}

