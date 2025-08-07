package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.ULong;
import kotlin.UnsignedKt;
import kotlin.collections.ULongIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

final class ULongProgressionIterator extends ULongIterator {
    private boolean hasNext;
    private final long nAk;
    private final long nAm;
    private long nAn;

    private ULongProgressionIterator(long v, long v1, long v2) {
        this.nAm = v1;
        boolean z = true;
        int v3 = UnsignedKt.Kkkkkkkkkkkkkkkkkkkkkk(v, v1);
        if(Long.compare(v2, 0L) <= 0) {
            if(v3 < 0) {
                z = false;
            }
        }
        else if(v3 > 0) {
            z = false;
        }
        this.hasNext = z;
        this.nAk = ULong.br(v2);
        if(!this.hasNext) {
            v = this.nAm;
        }
        this.nAn = v;
    }

    public ULongProgressionIterator(long v, long v1, long v2, DefaultConstructorMarker defaultConstructorMarker0) {
    }

    @Override  // kotlin.collections.ULongIterator
    public long eow() {
        long v = this.nAn;
        if(v == this.nAm) {
            if(this.hasNext) {
                this.hasNext = false;
                return v;
            }
            throw new NoSuchElementException();
        }
        this.nAn = ULong.br(this.nAk + v);
        return v;
    }

    @Override
    public boolean hasNext() {
    }
}

