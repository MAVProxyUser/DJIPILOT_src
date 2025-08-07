package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

public abstract class AbstractIterator implements Iterator, KMappedMarker {
    private Object nsS;
    private State nwf;

    protected final void done() {
    }

    private final boolean eoC() {
    }

    protected abstract void eoD();

    protected final void gr(Object object0) {
        this.nsS = object0;
        this.nwf = State.nxk;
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
}

