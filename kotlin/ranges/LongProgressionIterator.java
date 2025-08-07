package kotlin.ranges;

import kotlin.collections.LongIterator;

public final class LongProgressionIterator extends LongIterator {
    private boolean hasNext;
    private final long nAk;
    private final long nAm;
    private long nAn;

    public LongProgressionIterator(long v, long v1, long v2) {
        this.nAk = v2;
        this.nAm = v1;
        boolean z = true;
        int v3 = Long.compare(v, v1);
        if(Long.compare(this.nAk, 0L) <= 0) {
            if(v3 < 0) {
                z = false;
            }
        }
        else if(v3 > 0) {
            z = false;
        }
        this.hasNext = z;
        if(!this.hasNext) {
            v = this.nAm;
        }
        this.nAn = v;
    }

    public final long esj() {
    }

    @Override
    public boolean hasNext() {
    }

    @Override  // kotlin.collections.LongIterator
    public long nextLong() {
    }
}

