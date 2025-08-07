package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

public final class CompletedContinuation implements Continuation {
    public static final CompletedContinuation nyg;

    static {
        CompletedContinuation.nyg = new CompletedContinuation();
    }

    @Override  // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
    }

    @Override  // kotlin.coroutines.Continuation
    public void resumeWith(Object object0) {
    }

    @Override
    public String toString() {
        return "This continuation is already complete";
    }
}

