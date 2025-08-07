package kotlin.collections;

import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

final class SlidingWindowKt.windowedIterator.1 extends RestrictedSuspendLambda implements Function2 {
    final Iterator $iterator;
    final boolean $partialWindows;
    final boolean $reuseBuffer;
    final int $size;
    final int $step;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    private SequenceScope p$;

    SlidingWindowKt.windowedIterator.1(int v, int v1, Iterator iterator0, boolean z, boolean z1, Continuation continuation0) {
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

