package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

public abstract class DoubleIterator implements Iterator, KMappedMarker {
    public final Double next() {
    }

    @Override
    public Object next() {
    }

    public abstract double nextDouble();

    @Override
    public void remove() {
    }
}

