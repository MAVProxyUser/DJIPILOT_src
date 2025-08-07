package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

public abstract class RestrictedContinuationImpl extends BaseContinuationImpl {
    public RestrictedContinuationImpl(Continuation continuation0) {
    }

    @Override  // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
    }
}

