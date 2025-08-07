package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.FunctionBase;

public abstract class RestrictedSuspendLambda extends RestrictedContinuationImpl implements SuspendFunction, FunctionBase {
    private final int arity;

    public RestrictedSuspendLambda(int v) {
        this(v, null);
    }

    public RestrictedSuspendLambda(int v, Continuation continuation0) {
        super(continuation0);
        this.arity = v;
    }

    @Override  // kotlin.jvm.internal.FunctionBase
    public int getArity() {
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public String toString() {
    }
}

