package kotlin.coroutines;

import kotlin.Result;
import kotlin.jvm.functions.Function1;

public final class ContinuationKt.Continuation.1 implements Continuation {
    final CoroutineContext $context;
    final Function1 nya;

    public ContinuationKt.Continuation.1(CoroutineContext coroutineContext0, Function1 function10) {
    }

    @Override  // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
    }

    @Override  // kotlin.coroutines.Continuation
    public void resumeWith(Object object0) {
        Result result0 = Result.box-impl(object0);
        this.nya.invoke(result0);
    }
}

