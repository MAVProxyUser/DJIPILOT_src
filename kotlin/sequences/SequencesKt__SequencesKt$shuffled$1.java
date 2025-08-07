package kotlin.sequences;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

final class SequencesKt__SequencesKt.shuffled.1 extends RestrictedSuspendLambda implements Function2 {
    final Random $random;
    final Sequence $this_shuffled;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    private SequenceScope p$;

    SequencesKt__SequencesKt.shuffled.1(Sequence sequence0, Random random0, Continuation continuation0) {
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object object0, Continuation continuation0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(continuation0, "completion");
        Continuation continuation1 = new SequencesKt__SequencesKt.shuffled.1(this.$this_shuffled, this.$random, continuation0);
        continuation1.p$ = (SequenceScope)object0;
        return continuation1;
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object gA(Object object0) {
    }

    @Override  // kotlin.jvm.functions.Function2
    public final Object invoke(Object object0, Object object1) {
    }
}

