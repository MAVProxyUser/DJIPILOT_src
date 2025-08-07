package kotlin.coroutines.intrinsics;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

public final class IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted..inlined.createCoroutineFromSuspendFunction.IntrinsicsKt__IntrinsicsJvmKt.2 extends ContinuationImpl {
    final Continuation $completion;
    final CoroutineContext $context;
    final Function1 $this_createCoroutineUnintercepted$inlined;
    private int label;

    public IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted..inlined.createCoroutineFromSuspendFunction.IntrinsicsKt__IntrinsicsJvmKt.2(Continuation continuation0, CoroutineContext coroutineContext0, Continuation continuation1, CoroutineContext coroutineContext1, Function1 function10) {
        this.$completion = continuation0;
        this.$context = coroutineContext0;
        this.$this_createCoroutineUnintercepted$inlined = function10;
        super(continuation1, coroutineContext1);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public Object gA(Object object0) {
    }
}

