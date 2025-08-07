package kotlin.jvm.internal;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

final class ArrayIterator implements Iterator, KMappedMarker {
    private final Object[] array;
    private int index;

    public ArrayIterator(Object[] arr_object) {
    }

    public final Object[] eqm() {
    }

    @Override
    public boolean hasNext() {
    }

    @Override
    public Object next() {
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

