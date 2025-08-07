package kotlin.sequences;

import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

public final class SequencesKt___SequencesKt.minus.4 implements Sequence {
    final Sequence nBJ;
    final Sequence nBN;

    SequencesKt___SequencesKt.minus.4(Sequence sequence0, Sequence sequence1) {
    }

    @Override  // kotlin.sequences.Sequence
    public Iterator iterator() {
        HashSet hashSet0 = SequencesKt.Wwwwwwwwwwwwwww(this.nBN);
        if(hashSet0.isEmpty()) {
            return this.nBJ.iterator();
        }
        Function1 function10 = new SequencesKt___SequencesKt.minus.4.iterator.1(hashSet0);
        return SequencesKt.Wwwwwwwwwwwwwwwwwww(this.nBJ, function10).iterator();
    }
}

