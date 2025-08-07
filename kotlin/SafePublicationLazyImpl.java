package kotlin;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

final class SafePublicationLazyImpl implements Serializable, Lazy {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }
    }

    private volatile Object _value;
    private final Object final;
    private volatile Function0 initializer;
    private static final AtomicReferenceFieldUpdater nvK;
    public static final Companion nvL;

    static {
        SafePublicationLazyImpl.nvL = new Companion(null);
        SafePublicationLazyImpl.nvK = AtomicReferenceFieldUpdater.newUpdater(SafePublicationLazyImpl.class, Object.class, "_value");
    }

    public SafePublicationLazyImpl(Function0 function00) {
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

