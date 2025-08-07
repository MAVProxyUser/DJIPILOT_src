package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

public abstract class LongIterator implements Iterator, KMappedMarker {
    public final Long next() {
    }

    @Override
    public Object next() {
    }

    public abstract long nextLong();

    @Override
    public void remove() {
    }
}

