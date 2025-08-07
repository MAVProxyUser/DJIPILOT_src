package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.sequences.Sequence;

public final class ArraysKt___ArraysKt.asSequence..inlined.Sequence.9 implements Sequence {
    final char[] nwR;

    public ArraysKt___ArraysKt.asSequence..inlined.Sequence.9(char[] arr_c) {
    }

    @Override  // kotlin.sequences.Sequence
    public Iterator iterator() {
        return ArrayIteratorsKt.Kkkkkkk(this.nwR);
    }
}

