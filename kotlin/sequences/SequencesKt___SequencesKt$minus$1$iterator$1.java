package kotlin.sequences;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.BooleanRef;

final class SequencesKt___SequencesKt.minus.1.iterator.1 extends Lambda implements Function1 {
    final BooleanRef $removed;

    SequencesKt___SequencesKt.minus.1.iterator.1(SequencesKt___SequencesKt.minus.1 sequencesKt___SequencesKt$minus$10, BooleanRef ref$BooleanRef0) {
    }

    @Override  // kotlin.jvm.functions.Function1
    public Object invoke(Object object0) {
    }

    public final boolean invoke(Object object0) {
        if(!this.$removed.element && (Intrinsics.areEqual(object0, SequencesKt___SequencesKt.minus.1.this.nBK))) {
            this.$removed.element = true;
            return false;
        }
        return true;
    }
}

