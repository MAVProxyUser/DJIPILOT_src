package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.Grouping;
import kotlin.jvm.functions.Function1;

public final class SequencesKt___SequencesKt.groupingBy.1 implements Grouping {
    final Sequence nBI;
    final Function1 nwT;

    public SequencesKt___SequencesKt.groupingBy.1(Sequence sequence0, Function1 function10) {
    }

    @Override  // kotlin.collections.Grouping
    public Iterator eoK() {
        return this.nBI.iterator();
    }

    @Override  // kotlin.collections.Grouping
    public Object gu(Object object0) {
        return this.nwT.invoke(object0);
    }
}

