package kotlin.io;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

public final class LinesSequence.iterator.1 implements Iterator, KMappedMarker {
    private boolean done;
    private String nyP;
    final LinesSequence nyQ;

    LinesSequence.iterator.1(LinesSequence linesSequence0) {
        this.nyQ = linesSequence0;
        super();
    }

    @Override
    public boolean hasNext() {
    }

    @Override
    public Object next() {
    }

    public String next() {
        if(this.hasNext()) {
            String s = this.nyP;
            this.nyP = (String)0;
            Intrinsics.checkNotNull(s);
            return s;
        }
        throw new NoSuchElementException();
    }

    @Override
    public void remove() {
    }
}

