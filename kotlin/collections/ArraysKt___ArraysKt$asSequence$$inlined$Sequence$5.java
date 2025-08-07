package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.sequences.Sequence;

public final class ArraysKt___ArraysKt.asSequence..inlined.Sequence.5 implements Sequence {
    final long[] nwN;

    public ArraysKt___ArraysKt.asSequence..inlined.Sequence.5(long[] arr_v) {
    }

    @Override  // kotlin.sequences.Sequence
    public Iterator iterator() {
        return ArrayIteratorsKt.OO00(this.nwN);
    }
}

