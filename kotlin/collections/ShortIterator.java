package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

public abstract class ShortIterator implements Iterator, KMappedMarker {
    public final Short epi() {
    }

    @Override
    public Object next() {
    }

    public abstract short nextShort();

    @Override
    public void remove() {
    }
}

