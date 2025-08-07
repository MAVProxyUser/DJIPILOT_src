package kotlin;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function3;

final class DeepRecursiveScopeImpl extends DeepRecursiveScope implements Continuation {
    private Function3 nvx;
    private Continuation nvy;
    private Object result;
    private Object value;

    public DeepRecursiveScopeImpl(Function3 function30, Object object0) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeepRecursiveScopeImpl deepRecursiveScopeImpl0) {
    }

    public static final Continuation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeepRecursiveScopeImpl deepRecursiveScopeImpl0) {
    }

    private final Continuation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function3 function30, Continuation continuation0) {
        return new DeepRecursiveScopeImpl.crossFunctionCompletion..inlined.Continuation.1(EmptyCoroutineContext.INSTANCE, this, function30, continuation0);
    }

    public static final Function3 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeepRecursiveScopeImpl deepRecursiveScopeImpl0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeepRecursiveScopeImpl deepRecursiveScopeImpl0, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeepRecursiveScopeImpl deepRecursiveScopeImpl0, Continuation continuation0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeepRecursiveScopeImpl deepRecursiveScopeImpl0, Function3 function30) {
        deepRecursiveScopeImpl0.nvx = function30;
    }

    @Override  // kotlin.DeepRecursiveScope
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Continuation continuation0) {
    }

    @Override  // kotlin.DeepRecursiveScope
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeepRecursiveFunction deepRecursiveFunction0, Object object0, Continuation continuation0) {
    }

    public final Object enP() {
    }

    @Override  // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
    }

    @Override  // kotlin.coroutines.Continuation
    public void resumeWith(Object object0) {
    }
}

