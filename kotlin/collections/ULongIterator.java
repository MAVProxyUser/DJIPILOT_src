package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

public abstract class ULongIterator implements Iterator, KMappedMarker {
    public abstract long eow();

    public final long epr() {
    }

    @Override
    public Object next() {
    }

    @Override
    public void remove() {
    }
}

