package kotlin.sequences;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

final class SequencesKt___SequencesKt.zipWithNext.2 extends RestrictedSuspendLambda implements Function2 {
    final Sequence $this_zipWithNext;
    final Function2 $transform;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    private SequenceScope p$;

    SequencesKt___SequencesKt.zipWithNext.2(Sequence sequence0, Function2 function20, Continuation continuation0) {
        this.$this_zipWithNext = sequence0;
        this.$transform = function20;
        super(2, continuation0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object object0, Continuation continuation0) {
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object gA(Object object0) {
    }

    @Override  // kotlin.jvm.functions.Function2
    public final Object invoke(Object object0, Object object1) {
    }
}

