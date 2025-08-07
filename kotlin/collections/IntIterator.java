package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

public abstract class IntIterator implements Iterator, KMappedMarker {
    public final Integer next() {
    }

    @Override
    public Object next() {
        return this.next();
    }

    public abstract int nextInt();

    @Override
    public void remove() {
    }
}

