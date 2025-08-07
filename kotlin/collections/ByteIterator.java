package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

public abstract class ByteIterator implements Iterator, KMappedMarker {
    public final Byte next() {
    }

    @Override
    public Object next() {
    }

    public abstract byte nextByte();

    @Override
    public void remove() {
    }
}

