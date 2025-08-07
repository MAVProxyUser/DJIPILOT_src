package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

public abstract class FloatIterator implements Iterator, KMappedMarker {
    public final Float eoW() {
        return this.nextFloat();
    }

    @Override
    public Object next() {
    }

    public abstract float nextFloat();

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

