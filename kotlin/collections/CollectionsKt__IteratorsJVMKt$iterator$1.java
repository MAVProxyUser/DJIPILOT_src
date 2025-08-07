package kotlin.collections;

import java.util.Enumeration;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

public final class CollectionsKt__IteratorsJVMKt.iterator.1 implements Iterator, KMappedMarker {
    final Enumeration nwV;

    CollectionsKt__IteratorsJVMKt.iterator.1(Enumeration enumeration0) {
        this.nwV = enumeration0;
        super();
    }

    @Override
    public boolean hasNext() {
    }

    @Override
    public Object next() {
        return this.nwV.nextElement();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

