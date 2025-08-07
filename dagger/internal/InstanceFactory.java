package dagger.internal;

import dagger.Lazy;

public final class InstanceFactory implements Lazy, Factory {
    private static final InstanceFactory iRC;
    private final Object instance;

    static {
        InstanceFactory.iRC = new InstanceFactory(null);
    }

    private InstanceFactory(Object object0) {
    }

    private static InstanceFactory cML() {
    }

    public static Factory eJ(Object object0) {
        return new InstanceFactory(Preconditions.checkNotNull(object0, "instance cannot be null"));
    }

    public static Factory eK(Object object0) {
        return object0 == null ? InstanceFactory.cML() : new InstanceFactory(object0);
    }

    @Override  // dagger.Lazy, javax.inject.Provider
    public Object get() {
    }
}

