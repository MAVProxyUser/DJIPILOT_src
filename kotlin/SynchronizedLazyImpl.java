package kotlin;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

final class SynchronizedLazyImpl implements Serializable, Lazy {
    private volatile Object _value;
    private Function0 initializer;
    private final Object lock;

    public SynchronizedLazyImpl(Function0 function00, Object object0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function00, "initializer");
        super();
        this.initializer = function00;
        this._value = UNINITIALIZED_VALUE.nvV;
        if(object0 == null) {
            object0 = this;
        }
        this.lock = object0;
    }

    public SynchronizedLazyImpl(Function0 function00, Object object0, int v, DefaultConstructorMarker defaultConstructorMarker0) {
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

    private final Object writeReplace() {
    }
}

