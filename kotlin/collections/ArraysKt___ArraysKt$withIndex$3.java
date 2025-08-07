package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.jvm.internal.Lambda;

final class ArraysKt___ArraysKt.withIndex.3 extends Lambda implements Function0 {
    final short[] $this_withIndex;

    ArraysKt___ArraysKt.withIndex.3(short[] arr_v) {
        this.$this_withIndex = arr_v;
        super(0);
    }

    public final Iterator eoL() {
        return ArrayIteratorsKt.OO000000(this.$this_withIndex);
    }

    @Override  // kotlin.jvm.functions.Function0
    public Object invoke() {
    }
}

