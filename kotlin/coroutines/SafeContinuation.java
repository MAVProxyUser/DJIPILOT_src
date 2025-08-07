package kotlin.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SafeContinuation implements Continuation, CoroutineStackFrame {
    static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        private static void epQ() {
        }
    }

    private final Continuation nyc;
    private static final AtomicReferenceFieldUpdater nyd;
    private static final Companion nye;
    private volatile Object result;

    static {
    }

    public SafeContinuation(Continuation continuation0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(continuation0, "delegate");
        this(continuation0, CoroutineSingletons.UNDECIDED);
    }

    public SafeContinuation(Continuation continuation0, Object object0) {
    }

    public final Object epP() {
    }

    @Override  // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
    }

    @Override  // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
    }

    @Override  // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public StackTraceElement getStackTraceElement() {
    }

    @Override  // kotlin.coroutines.Continuation
    public void resumeWith(Object object0) {
    }

    @Override
    public String toString() {
    }
}

