package kotlin.coroutines;

import java.io.Serializable;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CombinedContext implements Serializable, CoroutineContext {
    static final class Serialized implements Serializable {
        public static final class Companion {
            private Companion() {
            }

            public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
            }
        }

        private final CoroutineContext[] elements;
        public static final Companion nxW;
        private static final long serialVersionUID;

        static {
        }

        public Serialized(CoroutineContext[] arr_coroutineContext) {
        }

        public final CoroutineContext[] epM() {
            return this.elements;
        }

        private final Object readResolve() {
            CoroutineContext[] arr_coroutineContext = this.elements;
            Object object0 = EmptyCoroutineContext.INSTANCE;
            for(int v = 0; v < arr_coroutineContext.length; ++v) {
                object0 = ((CoroutineContext)object0).plus(arr_coroutineContext[v]);
            }
            return object0;
        }
    }

    private final Element element;
    private final CoroutineContext left;

    public CombinedContext(CoroutineContext coroutineContext0, Element coroutineContext$Element0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(coroutineContext0, "left");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(coroutineContext$Element0, "element");
        super();
        this.left = coroutineContext0;
        this.element = coroutineContext$Element0;
    }

    private final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element coroutineContext$Element0) {
        return Intrinsics.areEqual(this.get(coroutineContext$Element0.epL()), coroutineContext$Element0);
    }

    private final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CombinedContext combinedContext0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // kotlin.coroutines.CoroutineContext
    public Object fold(Object object0, Function2 function20) {
    }

    @Override  // kotlin.coroutines.CoroutineContext
    public Element get(Key coroutineContext$Key0) {
    }

    @Override
    public int hashCode() {
    }

    @Override  // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(Key coroutineContext$Key0) {
    }

    @Override  // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext0) {
    }

    private final int size() {
    }

    @Override
    public String toString() {
        return "[" + ((String)this.fold("", CombinedContext.toString.1.nxX)) + "]";
    }

    private final Object writeReplace() {
    }
}

