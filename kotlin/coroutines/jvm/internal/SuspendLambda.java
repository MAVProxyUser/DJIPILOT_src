package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.FunctionBase;

public abstract class SuspendLambda extends ContinuationImpl implements SuspendFunction, FunctionBase {
    private final int arity;

    public SuspendLambda(int v) {
    }

    public SuspendLambda(int v, Continuation continuation0) {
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

