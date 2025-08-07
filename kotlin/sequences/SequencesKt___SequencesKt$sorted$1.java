package kotlin.sequences;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

public final class SequencesKt___SequencesKt.sorted.1 implements Sequence {
    final Sequence nBO;

    SequencesKt___SequencesKt.sorted.1(Sequence sequence0) {
        this.nBO = sequence0;
        super();
    }

    @Override  // kotlin.sequences.Sequence
    public Iterator iterator() {
        List list0 = SequencesKt.Wwwwwwwwwwwww(this.nBO);
        CollectionsKt.sort(list0);
        return list0.iterator();
    }
}

