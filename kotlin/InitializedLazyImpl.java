package kotlin;

import java.io.Serializable;

public final class InitializedLazyImpl implements Serializable, Lazy {
    private final Object value;

    public InitializedLazyImpl(Object object0) {
        this.value = object0;
    }

    @Override  // kotlin.Lazy
    public Object getValue() {
    }

    @Override  // kotlin.Lazy
    public boolean isInitialized() {
    }

    @Override
    public String toString() {
    }
}

