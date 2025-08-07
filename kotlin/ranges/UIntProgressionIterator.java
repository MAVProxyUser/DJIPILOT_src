package kotlin.ranges;

import kotlin.collections.UIntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

final class UIntProgressionIterator extends UIntIterator {
    private final int eXn;
    private boolean hasNext;
    private int next;
    private final int nzW;

    private UIntProgressionIterator(int v, int v1, int v2) {
    }

    public UIntProgressionIterator(int v, int v1, int v2, DefaultConstructorMarker defaultConstructorMarker0) {
        this(v, v1, v2);
    }

    @Override  // kotlin.collections.UIntIterator
    public int eor() {
    }

    @Override
    public boolean hasNext() {
    }
}

