package androidx.core.util;

import android.util.SparseIntArray;
import kotlin.collections.IntIterator;

public final class SparseIntArrayKt.keyIterator.1 extends IntIterator {
    final SparseIntArray WH;
    private int index;

    SparseIntArrayKt.keyIterator.1(SparseIntArray sparseIntArray0) {
    }

    public final int getIndex() {
        return this.index;
    }

    @Override
    public boolean hasNext() {
        return this.index < this.WH.size();
    }

    @Override  // kotlin.collections.IntIterator
    public int nextInt() {
    }

    public final void setIndex(int v) {
    }
}

