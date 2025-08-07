package kotlin.coroutines.jvm.internal;

import java.io.Serializable;
import kotlin.coroutines.Continuation;

public abstract class BaseContinuationImpl implements Serializable, Continuation, CoroutineStackFrame {
    private final Continuation completion;

    public BaseContinuationImpl(Continuation continuation0) {
    }

    public Continuation create(Object object0, Continuation continuation0) {
    }

    public Continuation create(Continuation continuation0) {
    }

    protected void epU() {
    }

    protected abstract Object gA(Object arg1);

    @Override  // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
    }

    public final Continuation getCompletion() {
    }

    @Override  // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public StackTraceElement getStackTraceElement() {
    }

    @Override  // kotlin.coroutines.Continuation
    public final void resumeWith(Object object0) {
    }

    @Override
    public String toString() {
    }
}

