package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class FilteringSequence implements Sequence {
    private final Sequence nAO;
    private final Function1 nAQ;
    private final boolean nAV;

    public FilteringSequence(Sequence sequence0, boolean z, Function1 function10) {
    }

    public FilteringSequence(Sequence sequence0, boolean z, Function1 function10, int v, DefaultConstructorMarker defaultConstructorMarker0) {
        if((v & 2) != 0) {
            z = true;
        }
        this(sequence0, z, function10);
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilteringSequence filteringSequence0) {
    }

    public static final Function1 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilteringSequence filteringSequence0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilteringSequence filteringSequence0) {
    }

    @Override  // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new FilteringSequence.iterator.1(this);
    }
}

