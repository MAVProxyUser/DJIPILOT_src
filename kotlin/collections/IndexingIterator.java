package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

public final class IndexingIterator implements Iterator, KMappedMarker {
    private int index;
    private final Iterator iterator;

    public IndexingIterator(Iterator iterator0) {
    }

    public final IndexedValue eoX() {
        int v = this.index;
        this.index = v + 1;
        if(v < 0) {
            CollectionsKt.eoS();
        }
        Object object0 = this.iterator.next();
        return new IndexedValue(v, object0);
    }

    @Override
    public final boolean hasNext() {
    }

    @Override
    public Object next() {
        return this.eoX();
    }

    @Override
    public void remove() {
    }
}

