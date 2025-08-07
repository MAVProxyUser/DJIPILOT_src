package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

public final class SequencesKt___SequencesKt.minus.2 implements Sequence {
    final Sequence nBJ;
    final Object[] nBL;

    SequencesKt___SequencesKt.minus.2(Sequence sequence0, Object[] arr_object) {
    }

    @Override  // kotlin.sequences.Sequence
    public Iterator iterator() {
        Function1 function10 = new SequencesKt___SequencesKt.minus.2.iterator.1(ArraysKt.Illlllll(this.nBL));
        return SequencesKt.Wwwwwwwwwwwwwwwwwww(this.nBJ, function10).iterator();
    }
}

