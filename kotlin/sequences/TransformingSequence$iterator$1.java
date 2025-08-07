package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMappedMarker;

public final class TransformingSequence.iterator.1 implements Iterator, KMappedMarker {
    private final Iterator iterator;
    final TransformingSequence nBX;

    TransformingSequence.iterator.1(TransformingSequence transformingSequence0) {
        this.nBX = transformingSequence0;
        super();
        this.iterator = transformingSequence0.nAO.iterator();
    }

    public final Iterator getIterator() {
        return this.iterator;
    }

    @Override
    public boolean hasNext() {
    }

    @Override
    public Object next() {
        Function1 function10 = this.nBX.nAY;
        Object object0 = this.iterator.next();
        return function10.invoke(object0);
    }

    @Override
    public void remove() {
    }
}

