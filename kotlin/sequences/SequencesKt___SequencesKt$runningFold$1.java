package kotlin.sequences;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

final class SequencesKt___SequencesKt.runningFold.1 extends RestrictedSuspendLambda implements Function2 {
    final Object $initial;
    final Function2 $operation;
    final Sequence $this_runningFold;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    private SequenceScope p$;

    SequencesKt___SequencesKt.runningFold.1(Sequence sequence0, Object object0, Function2 function20, Continuation continuation0) {
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object object0, Continuation continuation0) {
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object gA(Object object0) {
    }

    @Override  // kotlin.jvm.functions.Function2
    public final Object invoke(Object object0, Object object1) {
        return ((SequencesKt___SequencesKt.runningFold.1)this.create(object0, ((Continuation)object1))).gA(Unit.nwa);
    }
}

