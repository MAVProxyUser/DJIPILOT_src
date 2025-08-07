package kotlin.coroutines;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.IntRef;

final class CombinedContext.writeReplace.1 extends Lambda implements Function2 {
    final CoroutineContext[] $elements;
    final IntRef $index;

    CombinedContext.writeReplace.1(CoroutineContext[] arr_coroutineContext, IntRef ref$IntRef0) {
        this.$elements = arr_coroutineContext;
        this.$index = ref$IntRef0;
        super(2);
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Unit unit0, Element coroutineContext$Element0) {
    }

    @Override  // kotlin.jvm.functions.Function2
    public Object invoke(Object object0, Object object1) {
    }
}

