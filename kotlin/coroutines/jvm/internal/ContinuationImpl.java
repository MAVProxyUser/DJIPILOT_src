package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

public abstract class ContinuationImpl extends BaseContinuationImpl {
    private final CoroutineContext _context;
    private transient Continuation nyh;

    public ContinuationImpl(Continuation continuation0) {
    }

    public ContinuationImpl(Continuation continuation0, CoroutineContext coroutineContext0) {
        super(continuation0);
        this._context = coroutineContext0;
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    protected void epU() {
    }

    @Override  // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
    }

    public final Continuation intercepted() {
    }
}

