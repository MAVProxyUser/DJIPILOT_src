package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

public final class DistinctSequence implements Sequence {
    private final Function1 nAM;
    private final Sequence nAN;

    public DistinctSequence(Sequence sequence0, Function1 function10) {
    }

    @Override  // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new DistinctIterator(this.nAN.iterator(), this.nAM);
    }
}

