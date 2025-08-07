package kotlin;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;

public final class UnsafeLazyImpl implements Serializable, Lazy {
    private Object _value;
    private Function0 initializer;

    public UnsafeLazyImpl(Function0 function00) {
    }

    @Override  // kotlin.Lazy
    public Object getValue() {
    }

    @Override  // kotlin.Lazy
    public boolean isInitialized() {
        return this._value != UNINITIALIZED_VALUE.nvV;
    }

    @Override
    public String toString() {
    }

    private final Object writeReplace() {
    }
}

