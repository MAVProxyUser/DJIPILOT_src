package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

public final class DropSequence.iterator.1 implements Iterator, KMappedMarker {
    private final Iterator iterator;
    private int left;
    final DropSequence nAP;

    DropSequence.iterator.1(DropSequence dropSequence0) {
        this.nAP = dropSequence0;
        super();
        this.iterator = DropSequence.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dropSequence0).iterator();
        this.left = dropSequence0.count;
    }

    private final void drop() {
        while(this.left > 0 && (this.iterator.hasNext())) {
            this.iterator.next();
            --this.left;
        }
    }

    public final Iterator getIterator() {
    }

    public final int getLeft() {
    }

    @Override
    public boolean hasNext() {
    }

    @Override
    public Object next() {
    }

    @Override
    public void remove() {
    }

    public final void setLeft(int v) {
        this.left = v;
    }
}

