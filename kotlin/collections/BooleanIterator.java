package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

public abstract class BooleanIterator implements Iterator, KMappedMarker {
    public final Boolean eoM() {
        return Boolean.valueOf(this.nextBoolean());
    }

    @Override
    public Object next() {
    }

    public abstract boolean nextBoolean();

    @Override
    public void remove() {
    }
}

