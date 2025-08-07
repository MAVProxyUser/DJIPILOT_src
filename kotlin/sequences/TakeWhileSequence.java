package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

public final class TakeWhileSequence implements Sequence {
    private final Sequence nAO;
    private final Function1 nAQ;

    public TakeWhileSequence(Sequence sequence0, Function1 function10) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TakeWhileSequence takeWhileSequence0) {
        return takeWhileSequence0.nAO;
    }

    public static final Function1 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TakeWhileSequence takeWhileSequence0) {
    }

    @Override  // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new TakeWhileSequence.iterator.1(this);
    }
}

