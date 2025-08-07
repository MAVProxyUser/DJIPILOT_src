package kotlin.sequences;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class SequencesKt___SequencesJvmKt.filterIsInstance.1 extends Lambda implements Function1 {
    final Class $klass;

    SequencesKt___SequencesJvmKt.filterIsInstance.1(Class class0) {
    }

    @Override  // kotlin.jvm.functions.Function1
    public Object invoke(Object object0) {
    }

    public final boolean invoke(Object object0) {
        return this.$klass.isInstance(object0);
    }
}

