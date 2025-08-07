package kotlin.coroutines.intrinsics;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;

public final class IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted..inlined.createCoroutineFromSuspendFunction.IntrinsicsKt__IntrinsicsJvmKt.3 extends RestrictedContinuationImpl {
    final Continuation $completion;
    final Object $receiver$inlined;
    final Function2 $this_createCoroutineUnintercepted$inlined;
    private int label;

    public IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted..inlined.createCoroutineFromSuspendFunction.IntrinsicsKt__IntrinsicsJvmKt.3(Continuation continuation0, Continuation continuation1, Function2 function20, Object object0) {
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public Object gA(Object object0) {
        switch(this.label) {
            case 0: {
                this.label = 1;
                ResultKt.go(object0);
                Function2 function20 = this.$this_createCoroutineUnintercepted$inlined;
                if(function20 != null) {
                    return ((Function2)TypeIntrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(function20, 2)).invoke(this.$receiver$inlined, this);
                }
                throw new NullPointerException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
            }
            case 1: {
                this.label = 2;
                ResultKt.go(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
        }
    }
}

