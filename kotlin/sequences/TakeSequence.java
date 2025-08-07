package kotlin.sequences;

import java.util.Iterator;

public final class TakeSequence implements DropTakeSequence, Sequence {
    private final int count;
    private final Sequence nAO;

    public TakeSequence(Sequence sequence0, int v) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TakeSequence takeSequence0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TakeSequence takeSequence0) {
    }

    @Override  // kotlin.sequences.DropTakeSequence
    public Sequence YM(int v) {
    }

    @Override  // kotlin.sequences.DropTakeSequence
    public Sequence YN(int v) {
        return v < this.count ? new TakeSequence(this.nAO, v) : this;
    }

    @Override  // kotlin.sequences.Sequence
    public Iterator iterator() {
    }
}

